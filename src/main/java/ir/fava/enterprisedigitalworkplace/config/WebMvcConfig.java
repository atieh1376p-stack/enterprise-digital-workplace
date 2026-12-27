package ir.fava.enterprisedigitalworkplace.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "userIdAuditorAware")
@EnableJpaRepositories(basePackages = "ir.fava.enterprisedigitalworkplace")
@EntityScan(basePackages = {"ir.fava.enterprisedigitalworkplace"})
@EnableTransactionManagement
public class WebMvcConfig implements WebMvcConfigurer {

    @Value("${security.allowed-origins}")
    private List<String> allowedOrigins;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**").allowCredentials(true).allowedOrigins(allowedOrigins.toArray(String[]::new));
    }

}