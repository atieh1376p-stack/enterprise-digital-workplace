package ir.fava.enterprisedigitalworkplace.security.ratelimit;

import io.github.bucket4j.Bucket;
import io.github.bucket4j.ConsumptionProbe;
import ir.fava.enterprisedigitalworkplace.security.SecurityProperties;
import ir.fava.enterprisedigitalworkplace.util.ControllerUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RateLimitInterceptor implements HandlerInterceptor {

    private final BucketService bucketService;

    @Autowired
    SecurityProperties securityProperties;

    @Autowired
    public RateLimitInterceptor(BucketService bucketService) {
        this.bucketService = bucketService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        if (!securityProperties.getRateLimits().getEnabled()) return true;

        Bucket tokenBucket = bucketService.getBucket(ControllerUtil.getClientIP(request));
        ConsumptionProbe probe = tokenBucket.tryConsumeAndReturnRemaining(1);
        if (probe.isConsumed()) {
            return true;
        } else {
            long waitForRefill = probe.getNanosToWaitForRefill() / 1_000_000_000;
            response.addHeader("X-Rate-Limit-Retry-After-Seconds", String.valueOf(waitForRefill));
            response.sendError(HttpStatus.TOO_MANY_REQUESTS.value(), "{ \"message\": \"Too many requests\" }");
            return false;
        }
    }

}
