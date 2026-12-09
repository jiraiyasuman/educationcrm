package com.admin_service.config;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.transaction.TransactionAwareCacheManagerProxy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.BatchStrategies;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.cache.RedisCacheWriter;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
@Configuration
@EnableCaching
public class RedisCacheConfig {

    @Bean
    public CacheManager cacheManager(
            RedisConnectionFactory factory,
            StringRedisTemplate template) {

        // JSON serialization
        var serializer = new GenericJackson2JsonRedisSerializer()
                .configure(mapper -> mapper.findAndRegisterModules());

        // Redis cache configuration
        var config = RedisCacheConfiguration.defaultCacheConfig()
                .disableCachingNullValues()
                .computePrefixWith(
                    name -> "education:user_service:" + name + "::"
                )
                .serializeValuesWith(
                    RedisSerializationContext.SerializationPair
                        .fromSerializer(serializer)
                )
                .entryTtl((key, value) -> Duration.ofSeconds(
                    300 + ThreadLocalRandom.current().nextInt(61)
                ));

        // Redis cache writer
        var cacheWriter = RedisCacheWriter
                .nonLockingRedisCacheWriter(
                    factory,
                    BatchStrategies.scan(1000)
                );

        // Redis cache manager
        var delegate = RedisCacheManager.builder(cacheWriter)
                .cacheDefaults(config)
                .build();

        // Custom refresh cache manager
        return new TransactionAwareCacheManagerProxy(new RefreshCacheManager(delegate, template));
    }
}