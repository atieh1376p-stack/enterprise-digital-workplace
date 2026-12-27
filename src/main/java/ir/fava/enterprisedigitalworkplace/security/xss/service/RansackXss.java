package ir.fava.enterprisedigitalworkplace.security.xss.service;

import javax.servlet.http.HttpServletRequestWrapper;

public interface RansackXss {
    String ransackXss(HttpServletRequestWrapper requestWrapper, String name, String value);
}
