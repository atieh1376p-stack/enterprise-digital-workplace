package ir.fava.enterprisedigitalworkplace.security.log;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.encoder.PatternLayoutEncoder;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.rolling.RollingFileAppender;
import ch.qos.logback.core.rolling.SizeAndTimeBasedRollingPolicy;
import ch.qos.logback.core.util.FileSize;
import ir.fava.enterprisedigitalworkplace.security.SecurityProperties;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
@Slf4j
public class ExceptionRollingFileAppender {

    @Autowired
    SecurityProperties properties;

    @PostConstruct
    public void init() {
        createRollingFileAppender();
        createErrorRollingFileAppender();
    }

    private void createRollingFileAppender() {
        LoggerContext context = (LoggerContext) LoggerFactory.getILoggerFactory();
        Logger rootLogger = context.getLogger(Logger.ROOT_LOGGER_NAME);

        RollingFileAppender<ILoggingEvent> rollingFileAppender =
                new RollingFileAppender<>() {
                    @Override
                    protected void append(ILoggingEvent eventObject) {
                        if (!properties.getException().getFileAppenderEnabled()) return;
                        super.append(eventObject);
                    }
                };

        rollingFileAppender.setName("app-logger");
        rollingFileAppender.setAppend(true);
        rollingFileAppender.setContext(context);
        rollingFileAppender.setFile("logs/app-logger.log");
        rollingFileAppender.setEncoder(patternLayoutEncoder(rollingFileAppender, context));

        timeBasedRollingPolicy(rollingFileAppender, context, "app-logger");

        rollingFileAppender.start();
        rootLogger.addAppender(rollingFileAppender);
    }

    private void createErrorRollingFileAppender() {
        LoggerContext context = (LoggerContext) LoggerFactory.getILoggerFactory();
        Logger rootLogger = context.getLogger(Logger.ROOT_LOGGER_NAME);

        RollingFileAppender<ILoggingEvent> rollingFileAppender =
                new RollingFileAppender<>() {
                    @Override
                    protected void append(ILoggingEvent eventObject) {
                        if (!properties.getException().getFileAppenderEnabled()) return;
                        if (eventObject.getLevel().isGreaterOrEqual(Level.ERROR)) {
                            super.append(eventObject);
                        }
                    }
                };

        rollingFileAppender.setName("app-error-logger");
        rollingFileAppender.setAppend(true);
        rollingFileAppender.setContext(context);
        rollingFileAppender.setFile("logs/app-error-logger.log");
        rollingFileAppender.setEncoder(patternLayoutEncoder(rollingFileAppender, context));

        timeBasedRollingPolicy(rollingFileAppender, context, "app-error-logger");

        rollingFileAppender.start();
        rootLogger.addAppender(rollingFileAppender);
    }

    public PatternLayoutEncoder patternLayoutEncoder(
            RollingFileAppender<ILoggingEvent> rollingFileAppender,
            LoggerContext context) {

        PatternLayoutEncoder encoder = new PatternLayoutEncoder();
        encoder.setPattern("%d %-5level %logger{36} [%thread] %msg%n");
        encoder.setContext(context);
        encoder.setParent(rollingFileAppender);
        encoder.start();

        return encoder;
    }

    public void timeBasedRollingPolicy(
            RollingFileAppender<ILoggingEvent> rollingFileAppender,
            LoggerContext context,
            String filePrefix) {

        SizeAndTimeBasedRollingPolicy<ILoggingEvent> rollingPolicy =
                new SizeAndTimeBasedRollingPolicy<>();

        rollingPolicy.setContext(context);
        rollingPolicy.setParent(rollingFileAppender);
        rollingPolicy.setFileNamePattern(
                "logs/archived/" + filePrefix + "-%d{yyyy-MM-dd}.%i.log"
        );
        rollingPolicy.setMaxHistory(30);
        rollingPolicy.setMaxFileSize(FileSize.valueOf("2MB"));
        rollingPolicy.setTotalSizeCap(FileSize.valueOf("500MB"));

        rollingPolicy.start();

        rollingFileAppender.setRollingPolicy(rollingPolicy);
//        rollingFileAppender.setTriggeringPolicy(rollingPolicy);
    }
}
