package ir.fava.enterprisedigitalworkplace;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.support.SimpleCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.Primary;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
@EnableCaching
@EnableConfigurationProperties
@OpenAPIDefinition(servers = {@Server(url = "http://localhost:3001")})
@SecurityScheme(name = EnterpriseDigitalWorkplaceApplication.SWAGGER_SECURITY_SCHEMA_NAME, type = SecuritySchemeType.HTTP, scheme = "bearer")
@EnableAspectJAutoProxy(proxyTargetClass = true)
@EnableScheduling
public class EnterpriseDigitalWorkplaceApplication {

    public static final String API_PREFIX = "/api/";

    public static final String SWAGGER_SECURITY_SCHEMA_NAME = "bearer";

    public static void main(String[] args) {
        System.out.println("start enterprisedigitalworkplaceApplication");
        SpringApplication.run(EnterpriseDigitalWorkplaceApplication.class, args);
    }

    @Bean
    @Primary
    public CacheManager cacheManager() {
        SimpleCacheManager cacheManager = new SimpleCacheManager();
        return cacheManager;

    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
