package co.appointment.config;

import java.util.Objects;
import org.springframework.boot.cache.autoconfigure.CacheProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableCaching
@EnableConfigurationProperties({CacheProperties.class})
public class CacheConfig {

    @Bean
    public CacheManager cacheManager(final CacheProperties cacheProperties) {
        CaffeineCacheManager caffeineCacheManager = new CaffeineCacheManager();
        caffeineCacheManager.setCacheNames(cacheProperties.getCacheNames());
        caffeineCacheManager.setCacheSpecification(
                Objects.requireNonNull(cacheProperties.getCaffeine().getSpec()));
        return caffeineCacheManager;
    }
}
