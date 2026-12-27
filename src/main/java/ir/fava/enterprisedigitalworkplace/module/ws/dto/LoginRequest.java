package ir.fava.enterprisedigitalworkplace.module.ws.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;


@NoArgsConstructor
@Data
@Accessors(chain = true)
public class LoginRequest implements Serializable {

    private static final long serialVersionUID = 5926468583005150707L;

    @JsonProperty("Username")
    private String username;

    @JsonProperty("Password")
    private String password;

    @JsonProperty("Captcha")
    private String captcha;

    @JsonProperty("GUID")
    private String guid;
}
