package ir.fava.enterprisedigitalworkplace.security.ratelimit;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.concurrent.TimeUnit;

@Configuration
public class RateLimitConfig implements WebMvcConfigurer {

    @Autowired
    RateLimitInterceptor rateLimitInterceptor;

    @Bean("rateLimitCacheManager")
    public CaffeineCacheManager ehCacheManager() {
        CaffeineCacheManager cacheManager = new CaffeineCacheManager("rate-limit-cache");
        cacheManager.setCaffeine(Caffeine.newBuilder()
                .initialCapacity(1000000)
                .maximumSize(1000000)
                .expireAfterAccess(2, TimeUnit.HOURS)
                .weakKeys()
                .recordStats());
        return cacheManager;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(rateLimitInterceptor).addPathPatterns("/**");
    }

}