package com.admin_service.config;

import java.util.Collection;
import java.util.concurrent.*;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.cache.*;
import org.springframework.data.redis.core.StringRedisTemplate;

public final class RefreshCacheManager implements CacheManager {
 private final CacheManager delegate;
 private final StringRedisTemplate redis;
 private final ConcurrentHashMap<String, Cache> caches = new ConcurrentHashMap<>();
 public RefreshCacheManager(CacheManager delegate, StringRedisTemplate redis) {
	 this.delegate=delegate;
	 this.redis=redis;
	 }
 public Collection<String> getCacheNames(){
	 return delegate.getCacheNames();
	 }
 public Cache getCache(String name){
	 return caches.computeIfAbsent(name,n -> { 
		 Cache c=delegate.getCache(n); return c==null?null:new Wrapped(c); 
		 });
	 }
 private final class Wrapped implements Cache {
  private final Cache c;
  private final ConcurrentHashMap<Object, CompletableFuture<Object>> flights=new ConcurrentHashMap<>();
  Wrapped(Cache c){this.c=c;
  }
  public String getName(){
	  return c.getName();
	  }
  public Object getNativeCache(){
	  return c.getNativeCache();
	  }
  public ValueWrapper get(Object key){
	  return c.get(key);
	  }
  public <T> T get(Object key,Class<T> type){
	  return c.get(key,type);
	  }
  public void put(Object key,Object value){
	  if(value!=null)
		  c.put(key,value);
	  else
		  c.evict(key);
	  }
  public ValueWrapper putIfAbsent(Object key,Object value){
	  return c.putIfAbsent(key,value);
	  }
  public void evict(Object key){
	  c.evict(key);
	  }
  public void clear(){
	  c.clear();
	  }
  private boolean fresh(Object key){
   Long ttl=redis.getExpire("education:user_service:"+getName()+"::"+key,TimeUnit.SECONDS);
   return ttl!=null && ttl>45;
  }
  @SuppressWarnings("unchecked")
  public <T> T get(Object key,Callable<T> loader){
   ValueWrapper hit=c.get(key);
   // All service keys are strings, matching RedisCache's default key conversion.
   if(hit!=null){
    Long ttl=redis.getExpire("education:user_service:"+getName()+"::"+key,TimeUnit.SECONDS);
    if(ttl!=null && ttl>45)return (T)hit.get();
   }
   var mine=new CompletableFuture<Object>();
   var existing=flights.putIfAbsent(key,mine);
   if(existing!=null){
    if(hit!=null)return (T)hit.get();
    try{return (T)existing.get(10, TimeUnit.SECONDS);
    }catch(InterruptedException e){Thread.currentThread().interrupt(); throw new ValueRetrievalException(key,loader,e);
    }catch(TimeoutException e){throw new ValueRetrievalException(key,loader,e);
    }catch(ExecutionException e){
    	throw new ValueRetrievalException(key,loader,e.getCause());}
   }
   try{
    ValueWrapper latest=c.get(key);
    if(latest!=null && (hit==null || fresh(key))){mine.complete(latest.get());return (T)latest.get();}
    T value=loader.call();
    put(key,value); mine.complete(value);return value;
   }catch(Throwable e){
	   mine.completeExceptionally(e);
	   throw new ValueRetrievalException(key,loader,e);
	   }
   finally{flights.remove(key,mine);
   }
  }
 }
}
