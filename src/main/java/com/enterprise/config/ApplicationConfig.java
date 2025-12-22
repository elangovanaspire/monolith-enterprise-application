package com.enterprise.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import com.github.benmanes.caffeine.cache.Caffeine;

import java.time.Duration;

@Configuration
@EnableCaching
public class ApplicationConfig {

    @Bean
    public CacheManager cacheManager() {
        CaffeineCacheManager cacheManager = new CaffeineCacheManager("defaultCache");
        cacheManager.setCaffeine(Caffeine.newBuilder()
            .expireAfterWrite(Duration.ofMinutes(10))
            .maximumSize(500)
        );
        return cacheManager;
    }

    // Java 21 record for cache configuration
    public record CacheConfig(String name, int maxSize, Duration expiration) {}

    // Demonstrate Java 21 pattern matching
    public void printCacheConfig(CacheConfig config) {
        switch (config) {
            case CacheConfig(String name, int maxSize, Duration expiration) 
                when maxSize > 0 -> 
                    System.out.println(STR."Cache: \{name}, Max Size: \{maxSize}");
            default -> 
                System.out.println("Invalid cache configuration");
        }
    }
}
