package ir.fava.enterprisedigitalworkplace.security.xss.filter;


import ir.fava.enterprisedigitalworkplace.security.xss.http.wrappers.CaptureRequestWrapper;
import ir.fava.enterprisedigitalworkplace.security.xss.service.RansackXss;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;


public class CustomXssFilter implements Filter {

    private RansackXss ransackXss;

    public CustomXssFilter(RansackXss ransackXss) {
        if (ransackXss == null) {
            throw new IllegalArgumentException("ransackXss can't be null");
        }
        this.ransackXss = ransackXss;
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        filterChain.doFilter(new CaptureRequestWrapper((HttpServletRequest) servletRequest, ransackXss), servletResponse);
    }

    @Override
    public void destroy() {

    }
}
