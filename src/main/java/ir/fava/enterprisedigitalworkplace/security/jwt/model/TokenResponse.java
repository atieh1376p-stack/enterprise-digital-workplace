package ir.fava.enterprisedigitalworkplace.security.jwt.model;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

@Data
@Accessors(chain = true)
public class TokenResponse {

    private String apiToken;

    private String refreshToken;

    private Date tokenExpirationTime;
}
