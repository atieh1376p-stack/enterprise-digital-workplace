package ir.fava.enterprisedigitalworkplace.security.xss.annotation;

import java.lang.annotation.*;


@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface HtmlXssFilter {
}