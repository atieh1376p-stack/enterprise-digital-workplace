package ir.fava.enterprisedigitalworkplace.module.ws;

import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.io.Serializable;
import java.util.Map;

@Configuration
@ConfigurationProperties(prefix = "ws")
@Data
@Accessors(chain = true)
public class WSProperties implements Serializable {

    private static final long serialVersionUID = 1L;

    private String ssoServiceUrl;

    private String loginPath;

    private String refreshTokenPath;

    private String getUserPath;

    private String checkTokenValidityPath;

    private boolean ssoJwtEnabled;

    private Map<String, Service> dataServices;

    @Data
    @Accessors(chain = true)
    public static class Service {

        private String title;

        private boolean enabled;

        private String pushPath;

        private String getUrl;
    }

}
