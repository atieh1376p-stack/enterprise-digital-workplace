package ir.fava.enterprisedigitalworkplace.security.xss.service;

import ir.fava.enterprisedigitalworkplace.util.ControllerUtil;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.safety.Safelist;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;

@Component
@Slf4j
public class DefaultRansackXssImpl implements RansackXss {

    @Autowired
    XssCatcher xssCatcher;

    private Document.OutputSettings outputSetting = new Document.OutputSettings().prettyPrint(false);

    @Override
    public String ransackXss(HttpServletRequestWrapper requestWrapper, String name, String value) {
        if (name.equalsIgnoreCase("User-Agent")) return value;
        if (value != null) {
            String temp = Jsoup.clean(value, "", Safelist.none(), outputSetting);
            if (!value.equals(temp)) {
                xssCatcher.fireXssCatched(ControllerUtil.getClientIP((HttpServletRequest) requestWrapper.getRequest()), (HttpServletRequest) requestWrapper.getRequest());
            }
            return temp;
        }
        return value;
    }
}
