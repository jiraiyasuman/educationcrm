package com.admin_service.config;

import com.admin_service.entity.Entry;
import com.admin_service.entity.Hot;
import com.fasterxml.jackson.databind.*;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Component;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.transaction.support.*;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.Supplier;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import jakarta.annotation.PreDestroy;

@Component
public class SwrCache {
    private final StringRedisTemplate redis;
    private final ObjectMapper mapper;
    private final ThreadPoolExecutor pool = new ThreadPoolExecutor(2,4,30,TimeUnit.SECONDS,
        new ArrayBlockingQueue<>(64),new ThreadPoolExecutor.AbortPolicy());
    private final ConcurrentMap<String,Hot> hot = new ConcurrentHashMap<>();
    private final Set<String> queued = ConcurrentHashMap.newKeySet();
    public SwrCache(StringRedisTemplate redis,ObjectMapper mapper) {
    	this.redis=redis;
    	this.mapper=mapper;
    	}
    public JavaType type(Class<?> t){
    	return mapper.getTypeFactory().constructType(t);
    	}
    public JavaType list(Class<?> t){
    	return mapper.getTypeFactory().constructCollectionType(List.class,t);
    	}
    private String prefix(String region){
    	return "admin:swr:{"+region+"}:";
    	}
    private String generation(String region){
    	String v=redis.opsForValue().get(prefix(region)+"gen");
    	return v==null?"0":v;
    	}
    private String hash(String key){
    	try{return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(key.getBytes(StandardCharsets.UTF_8)));
    	}catch(Exception e){
    		throw new IllegalStateException(e);
    		}
    	}
    private String key(String region,String generation,String key){
    	return prefix(region)+generation+":"+hash(key);
    	}
    private Entry read(String key){
    	String raw=redis.opsForValue().get(key);
    	if(raw==null)
    		return null;
    	try{return mapper.readValue(raw,Entry.class);
    	}catch(Exception e){
    		throw new IllegalStateException(e);
    		}
    	}
    private <T> T decode(Entry e,JavaType type){
    	return mapper.convertValue(e.value(),type);
    	}
    public <T> T get(String region,String logical,JavaType type,Supplier<T> loader,boolean proactive){
        String gen=generation(region), k=key(region,gen,logical);
        if(proactive && (hot.size()<256 || hot.containsKey(region+":"+logical))) hot.put(region+":"+logical,new Hot(region,logical,type,loader,System.currentTimeMillis()));
        Entry e=read(k);
        if(e!=null){if(e.freshUntil()<=System.currentTimeMillis()) enqueue(region,gen,k,loader);return decode(e,type);}
        long deadline=System.nanoTime()+TimeUnit.SECONDS.toNanos(3);
        do { 
        	if(load(region,gen,k,loader)) {Entry loaded=read(k);if(loaded!=null && gen.equals(generation(region)))return decode(loaded,type);}
            gen=generation(region);k=key(region,gen,logical);e=read(k);if(e!=null)return decode(e,type);
            try{Thread.sleep(50+ThreadLocalRandom.current().nextInt(50));}catch(InterruptedException ex){Thread.currentThread().interrupt();throw new IllegalStateException(ex);}
        }while(System.nanoTime()<deadline);
        throw new IllegalStateException("Cache fill busy; retry later");
    }
    private void enqueue(String region,String gen,String k,Supplier<?> loader){if(!queued.add(k))return;try{pool.execute(()->{try{load(region,gen,k,loader);}catch(RuntimeException ex){org.slf4j.LoggerFactory.getLogger(SwrCache.class).warn("Cache refresh failed for {}",region,ex);}finally{queued.remove(k);}});}catch(RejectedExecutionException ex){queued.remove(k);}}
    private boolean load(String region,String gen,String k,Supplier<?> loader){
        String lock=k+":lock", token=UUID.randomUUID().toString();
        if(!Boolean.TRUE.equals(redis.opsForValue().setIfAbsent(lock,token,Duration.ofSeconds(60))))return false;
        try{
            Entry existing=read(k);if(existing!=null && existing.freshUntil()>System.currentTimeMillis())return true;
            if(!gen.equals(generation(region)))return false;
            Object value=loader.get();long soft=300+ThreadLocalRandom.current().nextLong(61), hard=soft+600;
            String raw=mapper.writeValueAsString(new Entry(System.currentTimeMillis()+soft*1000,mapper.valueToTree(value)));
            Long ok=redis.execute(new DefaultRedisScript<>("local g=redis.call('GET',KEYS[1]) or '0'; if g==ARGV[1] and redis.call('GET',KEYS[2])==ARGV[2] then redis.call('SET',KEYS[3],ARGV[3],'EX',ARGV[4]); return 1 end; return 0",Long.class),List.of(prefix(region)+"gen",lock,k),gen,token,raw,Long.toString(hard));
            return Long.valueOf(1).equals(ok);
        }catch(RuntimeException e){throw e;}catch(Exception e){throw new IllegalStateException(e);}finally{redis.execute(new DefaultRedisScript<>("if redis.call('GET',KEYS[1])==ARGV[1] then return redis.call('DEL',KEYS[1]) end; return 0",Long.class),List.of(lock),token);}
    }
    @Scheduled(fixedDelay=15000)
    public void refreshHot(){
    	long now=System.currentTimeMillis();
    	hot.forEach((id,h)->{
    		if(now-h.seen()>900000){hot.remove(id,h);
    		return;
    		}try{
    			String gen=generation(h.region()),k=key(h.region(),gen,h.key());
    			Entry e=read(k);
    			if(e==null || e.freshUntil()<=now)enqueue(h.region(),gen,k,h.loader());
    			}catch(RuntimeException ex){
    				org.slf4j.LoggerFactory.getLogger(SwrCache.class).warn("Refresh scan failed",ex);
    				}
    		});
    	}
    public void invalidate(String region){
    	Runnable action=()->redis.opsForValue().set(prefix(region)+"gen",UUID.randomUUID().toString());
    	if(TransactionSynchronizationManager.isActualTransactionActive() && TransactionSynchronizationManager.isSynchronizationActive())TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization(){
    		@Override 
    		public void afterCommit(){
    			action.run();
    		}});
    	else
    		action.run();
    	}
    @PreDestroy public void close(){
    	pool.shutdown();
    	}
}
