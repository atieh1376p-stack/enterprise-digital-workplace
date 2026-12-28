package ir.fava.enterprisedigitalworkplace.security.log;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.UnsynchronizedAppenderBase;
import eu.bitwalker.useragentutils.UserAgent;
import ir.fava.enterprisedigitalworkplace.security.SecurityProperties;
import ir.fava.enterprisedigitalworkplace.security.log.dao.ExceptionLogModelDao;
import ir.fava.enterprisedigitalworkplace.security.log.model.ExceptionLogModel;
import ir.fava.enterprisedigitalworkplace.util.ControllerUtil;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ExceptionDBAppender extends UnsynchronizedAppenderBase<ILoggingEvent> {

    @Autowired
    ExceptionLogModelDao exceptionLogModelDao;

    @Autowired
    SecurityProperties properties;

    @Override
    protected void append(ILoggingEvent eventObject) {
        if (!properties.getException().getDbAppenderEnabled()) return;

        ExceptionLogModel logModel = new ExceptionLogModel();
        logModel.setMessage(eventObject.getMessage());
        logModel.setLevel(eventObject.getLevel().levelStr);
        logModel.setLoggerName(eventObject.getLoggerName());
        Long userId = null;
        HttpServletRequest request = null;
        if (eventObject.getThrowableProxy() != null) {
            logModel.setExceptionClass(eventObject.getThrowableProxy().getClassName());
            List<String> list = Arrays.stream(eventObject.getThrowableProxy().getStackTraceElementProxyArray()).map(stackTraceElement -> stackTraceElement.toString()).collect(Collectors.toList());
            list.add(0, eventObject.getThrowableProxy().getMessage());
            logModel.setTrace(String.join("\n", list));
        }
        if (eventObject.getArgumentArray() != null) {
            List<String> traces = new LinkedList<>();
            for (Object o : eventObject.getArgumentArray()) {
                if (o == null) continue;
                if (o instanceof Throwable) {
                    Throwable excep = (Throwable) o;
                    logModel.setExceptionClass(excep.getClass().getName());
                    logModel.setMessage(excep.toString());
                    List<String> list = Arrays.stream(excep.getStackTrace()).map(stackTraceElement -> stackTraceElement.toString()).collect(Collectors.toList());
                    list.add(0, excep.getMessage());
                    traces.addAll(list);
                } else if (o instanceof HttpServletRequest) {
                    request = (HttpServletRequest) o;
                    logModel.setRequestURL(String.valueOf(request.getAttribute(RequestDispatcher.ERROR_REQUEST_URI)));
                    logModel.setUserAgentString(request.getHeader("User-Agent"));

                    UserAgent userAgent = UserAgent.parseUserAgentString(request.getHeader("User-Agent"));
                    logModel.setIp(ControllerUtil.getClientIP(request));
                    if (userAgent != null) {
                        logModel.setUserAgentString(request.getHeader("User-Agent"));
                        logModel.setBrowserName(userAgent.getBrowser().getName());
                        logModel.setBrowserType(userAgent.getBrowser().getBrowserType().getName());
                        if (userAgent.getBrowserVersion() != null)
                            logModel.setBrowserVersion(userAgent.getBrowserVersion().getVersion());
                        if (userAgent.getOperatingSystem() != null)
                            logModel.setOperatingSystemName(userAgent.getOperatingSystem().getName());
                        if (userAgent.getOperatingSystem() != null && userAgent.getOperatingSystem().getDeviceType() != null)
                            logModel.setDeviceType(userAgent.getOperatingSystem().getDeviceType().getName());
                    }
                }
            }
            if (!traces.isEmpty())
                logModel.setTrace(String.join("\n", traces));
        }
        logModel.setUserId(userId);
        exceptionLogModelDao.save(logModel);
    }

    @PostConstruct
    public void init() {
        LoggerContext context = (LoggerContext) LoggerFactory.getILoggerFactory();
        Logger rootLogger = context.getLogger(Logger.ROOT_LOGGER_NAME);
        rootLogger.addAppender(this);
        setContext(context);
        start();
    }


}
