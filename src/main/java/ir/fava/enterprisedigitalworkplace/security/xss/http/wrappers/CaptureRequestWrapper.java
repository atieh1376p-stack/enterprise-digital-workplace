package ir.fava.enterprisedigitalworkplace.security.xss.http.wrappers;


import ir.fava.enterprisedigitalworkplace.security.xss.service.RansackXss;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;


public class CaptureRequestWrapper extends HttpServletRequestWrapper {

    private RansackXss ransackXss;

    public CaptureRequestWrapper(HttpServletRequest servletRequest, RansackXss ransackXss) {
        super(servletRequest);
        this.ransackXss = ransackXss;
    }

    @Override
    public String[] getParameterValues(String parameter) {
        String[] values = super.getParameterValues(parameter);
        if (values == null) {
            return null;
        }
        int count = values.length;
        String[] encodedValues = new String[count];
        for (int i = 0; i < count; i++) {
            encodedValues[i] = ransackXss.ransackXss(this, parameter, values[i]);
        }
        return encodedValues;
    }

    @Override
    public String getParameter(String parameter) {
        String value = super.getParameter(parameter);
        return ransackXss.ransackXss(this, parameter, value);
    }

    @Override
    public String getHeader(String name) {
        String value = super.getHeader(name);
        return ransackXss.ransackXss(this, name, value);
    }


}