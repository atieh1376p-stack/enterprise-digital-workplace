package ir.fava.enterprisedigitalworkplace.security.ratelimit;

import io.github.bucket4j.Bucket;
import ir.fava.enterprisedigitalworkplace.security.SecurityProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class BucketService {

    @Autowired
    SecurityProperties securityProperties;

    @Cacheable(value = "rate-limit-cache", cacheManager = "rateLimitCacheManager")
    public Bucket getBucket(String remoteAddress) {

        return Bucket.builder()
                .addLimit(limit -> limit
                        .capacity(securityProperties.getRateLimits().getCapacity())
                        .refillIntervally(
                                securityProperties.getRateLimits().getCapacity(),
                                Duration.of(1, securityProperties.getRateLimits().getUnit())
                        ))
                .build();
    }
}