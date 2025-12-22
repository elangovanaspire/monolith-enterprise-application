package com.enterprise.config;

import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.cache.CacheManager;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;

@Configuration
@EnableCaching
public class PerformanceConfig {

    @Bean
    public CacheManager cacheManager() {
        return new ConcurrentMapCacheManager("defaultCache");
    }

    // Java 21 Virtual Threads Configuration
    @Bean
    public java.util.concurrent.Executor virtualThreadExecutor() {
        return Thread.ofVirtual().executor();
    }
}
