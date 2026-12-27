package ir.fava.enterprisedigitalworkplace.security.xss.config;

import ir.fava.enterprisedigitalworkplace.security.xss.filter.CustomXssFilter;
import ir.fava.enterprisedigitalworkplace.security.xss.service.DefaultRansackXssImpl;
import ir.fava.enterprisedigitalworkplace.security.xss.service.HtmlRansackXssImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DependsOn("xssFiltersConfiguration")
public class XssFilterConfig {

    @Autowired
    DefaultRansackXssImpl defaultRansackXssImpl;

    @Autowired
    HtmlRansackXssImpl htmlRansackXssImpl;

    @Autowired
    private XssFiltersConfiguration xssFiltersConfiguration;

    @Bean
    public FilterRegistrationBean xssFilterRegistration() {
        FilterRegistrationBean registration = new FilterRegistrationBean();
        registration.setFilter(new CustomXssFilter(defaultRansackXssImpl));
        registration.setName("xssFilterRegistration");
        registration.setOrder(3);
        List<String> patters = xssFiltersConfiguration.xssMatches();
        if (patters.size() > 0) {
            registration.addUrlPatterns(patters.toArray(new String[patters.size()]));
        } else {
            registration.setEnabled(false);
        }
        return registration;
    }


    @Bean
    public FilterRegistrationBean htmlXssFilterRegistration() {
        FilterRegistrationBean registration = new FilterRegistrationBean();
        registration.setFilter(new CustomXssFilter(htmlRansackXssImpl));
        registration.setName("htmlXssFilterRegistration");
        registration.setOrder(4);
        List<String> patters = xssFiltersConfiguration.htmlXSSMatches();
        if (patters.size() > 0) {
            registration.addUrlPatterns(patters.toArray(new String[patters.size()]));
        } else {
            registration.setEnabled(false);
        }
        return registration;
    }


}
