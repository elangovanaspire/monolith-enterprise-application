package com.ross.config;

import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.CacheManager;
import org.springframework.cache.ehcache.EhCacheCacheManager;
import org.springframework.cache.ehcache.EhCacheManagerFactoryBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

import net.sf.ehcache.config.CacheConfiguration;
import net.sf.ehcache.config.PersistenceConfiguration;
import net.sf.ehcache.store.MemoryStoreEvictionPolicy;

/**
 * Centralized cache configuration for the application.
 * Configures EhCache as the primary caching provider.
 */
@Configuration
@EnableCaching
public class CacheConfiguration {

    /**
     * Creates and configures the EhCache manager factory bean.
     * 
     * @return EhCacheManagerFactoryBean configured with custom cache settings
     */
    @Bean
    public EhCacheManagerFactoryBean ehCacheManagerFactoryBean() {
        EhCacheManagerFactoryBean factoryBean = new EhCacheManagerFactoryBean();
        factoryBean.setConfigLocation(new ClassPathResource("ehcache.xml"));
        factoryBean.setShared(true);
        return factoryBean;
    }

    /**
     * Creates a cache manager using the EhCache manager.
     * 
     * @param ehCacheManagerFactoryBean The EhCache manager factory bean
     * @return Configured CacheManager
     */
    @Bean
    public CacheManager cacheManager(EhCacheManagerFactoryBean ehCacheManagerFactoryBean) {
        return new EhCacheCacheManager(ehCacheManagerFactoryBean.getObject());
    }

    /**
     * Creates a default cache configuration for the application.
     * This method can be extended to create more specific cache configurations.
     * 
     * @return Default CacheConfiguration
     */
    private CacheConfiguration createDefaultCacheConfiguration() {
        return new CacheConfiguration()
            .eternal(false)
            .timeToIdleSeconds(300)
            .timeToLiveSeconds(600)
            .memoryStoreEvictionPolicy(MemoryStoreEvictionPolicy.LRU)
            .maxEntriesLocalHeap(1000)
            .persistence(new PersistenceConfiguration().strategy(PersistenceConfiguration.Strategy.NONE));
    }
}
