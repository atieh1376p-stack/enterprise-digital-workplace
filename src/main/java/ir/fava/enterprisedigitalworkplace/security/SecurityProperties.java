package ir.fava.enterprisedigitalworkplace.security;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.io.Serializable;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Configuration
@ConfigurationProperties(prefix = "security")
@Data
@Accessors(chain = true)
public class SecurityProperties implements Serializable {

    private static final long serialVersionUID = 1L;

    private RateLimitModel rateLimits;

    private ExceptionModel exception;

    private UploadFile uploadFile;

    @Data
    @NoArgsConstructor
    public static class RateLimitModel implements Serializable {

        private static final long serialVersionUID = 1L;

        private Boolean enabled;

        private long capacity;

        private long time;

        private ChronoUnit unit = ChronoUnit.MINUTES;

        public Boolean getEnabled() {
            return enabled == null ? false : enabled;
        }
    }

    @Data
    @NoArgsConstructor
    public static class ExceptionModel implements Serializable {
        private static final long serialVersionUID = 1L;

        private Boolean dbAppenderEnabled;

        private Boolean fileAppenderEnabled;

        public Boolean getDbAppenderEnabled() {
            return dbAppenderEnabled == null ? false : dbAppenderEnabled;
        }

        public Boolean getFileAppenderEnabled() {
            return fileAppenderEnabled == null ? false : fileAppenderEnabled;
        }
    }

    @Data
    @NoArgsConstructor
    public static class UploadFile implements Serializable {
        private static final long serialVersionUID = 1L;

        private List<String> validExtension;

    }
}
