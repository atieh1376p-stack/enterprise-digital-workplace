package ir.fava.enterprisedigitalworkplace.security.xss.config;

import ir.fava.enterprisedigitalworkplace.security.xss.annotation.HtmlXssFilter;
import ir.fava.enterprisedigitalworkplace.security.xss.annotation.NoXssFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


@Component
@DependsOn("requestMappingHandlerMapping")
public class XssFiltersConfiguration {

    @Autowired
    private RequestMappingHandlerMapping requestMappingHandlerMapping;

    public List<String> xssMatches() {
        List<String> urls = new ArrayList<String>();
        Map<RequestMappingInfo, HandlerMethod> handlerMethods =
                this.requestMappingHandlerMapping.getHandlerMethods();
        for (Map.Entry<RequestMappingInfo, HandlerMethod> item : handlerMethods.entrySet()) {
            RequestMappingInfo mapping = item.getKey();
            HandlerMethod method = item.getValue();
            if (mapping.getPathPatternsCondition() != null && mapping.getPathPatternsCondition().getPatterns() != null) {
                for (String urlPattern : mapping.getPathPatternsCondition().getPatternValues()) {
                    if (!method.hasMethodAnnotation(HtmlXssFilter.class) && !method.hasMethodAnnotation(NoXssFilter.class)) {
                        urls.add(urlPattern);
                    }
                }
            }
        }
        return urls;
    }

    public List<String> htmlXSSMatches() {
        List<String> urls = new ArrayList<String>();
        Map<RequestMappingInfo, HandlerMethod> handlerMethods =
                this.requestMappingHandlerMapping.getHandlerMethods();
        for (Map.Entry<RequestMappingInfo, HandlerMethod> item : handlerMethods.entrySet()) {
            RequestMappingInfo mapping = item.getKey();
            HandlerMethod method = item.getValue();
            if (mapping.getPathPatternsCondition() != null && mapping.getPathPatternsCondition().getPatterns() != null) {
                for (String urlPattern : mapping.getPathPatternsCondition().getPatternValues()) {
                    if (method.hasMethodAnnotation(HtmlXssFilter.class) && !method.hasMethodAnnotation(NoXssFilter.class)) {
                        urls.add(urlPattern);
                    }
                }
            }
        }
        return urls;
    }

}