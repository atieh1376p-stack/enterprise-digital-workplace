package ir.fava.enterprisedigitalworkplace.security.xss.service;

import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;
import java.util.LinkedList;
import java.util.List;

@Component
public class XssCatcher {

    List<XssListener> xssListeners = new LinkedList<>();

    public void addXssListener(XssListener xssListener) {
        xssListeners.add(xssListener);
    }

    public void removeXssListener(XssListener xssListener) {
        xssListeners.remove(xssListener);
    }

    public void fireXssCatched(String ip, HttpServletRequest request) {
        for (XssListener xssListener : xssListeners) {
            xssListener.xssAttackCatches(ip, request);
        }
    }

    public interface XssListener {

        void xssAttackCatches(String ip, HttpServletRequest request);
    }
}
