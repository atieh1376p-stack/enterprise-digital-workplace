package ir.fava.enterprisedigitalworkplace.security.xss.service;

import jakarta.servlet.http.HttpServletRequestWrapper;

public interface RansackXss {
    String ransackXss(HttpServletRequestWrapper requestWrapper, String name, String value);
}
