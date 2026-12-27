package ir.fava.enterprisedigitalworkplace.security.xss.exception;

public class XssException extends Exception {

    public XssException(String paramOrHeaderName, String value) {
        super(String.format("XSS attack with paramOrHeaderName : '%s' and value : '%s'", paramOrHeaderName, value));
    }
}
