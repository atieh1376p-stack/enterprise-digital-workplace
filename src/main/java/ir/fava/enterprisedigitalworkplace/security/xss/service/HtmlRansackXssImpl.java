package ir.fava.enterprisedigitalworkplace.security.xss.service;

import ir.fava.enterprisedigitalworkplace.util.ControllerUtil;
import lombok.extern.slf4j.Slf4j;
import org.owasp.validator.html.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.ResourceUtils;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import java.io.FileNotFoundException;

@Component
@Slf4j
public class HtmlRansackXssImpl implements RansackXss {

    private final XssCatcher xssCatcher;

    private Policy policy;

    private AntiSamy antiSamy;

    @Autowired
    public HtmlRansackXssImpl(XssCatcher xssCatcher) {
        this.xssCatcher = xssCatcher;
        try {
            policy = Policy.getInstance(ResourceUtils.getURL("classpath:antisamy.xml"));
            antiSamy = new AntiSamy();
        } catch (PolicyException e) {
            e.printStackTrace();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws Exception {
        Policy policy = Policy.getInstance(ResourceUtils.getFile("classpath:antisamy.xml"));
        AntiSamy antiSamy = new AntiSamy();
        CleanResults cleanResults = antiSamy.scan("{\"pages\":[{\"name\":\"صفحه 1\",\"elements\":[{\"type\":\"text\",\"name\":\"سوال1\",\"title\":\"نام و نام خانوادگی\",\"isRequired\":true},{\"type\":\"text\",\"name\":\"سوال2\",\"title\":\"کد ملی\",\"isRequired\":true}]}]}", policy);
        System.out.println(cleanResults.getErrorMessages());
        System.out.println(cleanResults.getNumberOfErrors());
        System.out.println(cleanResults.getCleanHTML().replace("&quot;", "\""));
    }

    @Override
    public String ransackXss(HttpServletRequestWrapper requestWrapper, String name, String value) {
        if (name.equalsIgnoreCase("User-Agent")) return value;
        if (value != null && policy != null && antiSamy != null) {
            CleanResults cleanResults;
            try {
                cleanResults = antiSamy.scan(value, policy);
                String temp = cleanResults.getCleanHTML();
                if (cleanResults.getErrorMessages().size() > 3) {
                    xssCatcher.fireXssCatched(ControllerUtil.getClientIP((HttpServletRequest) requestWrapper.getRequest()), (HttpServletRequest) requestWrapper.getRequest());
                }
                return temp.replace("&quot;", "\"");
            } catch (ScanException e) {
                e.printStackTrace();
            } catch (PolicyException e) {
                e.printStackTrace();
            }
        }
        return value;
    }
}
