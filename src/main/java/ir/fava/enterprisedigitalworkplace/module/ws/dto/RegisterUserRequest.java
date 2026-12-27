package ir.fava.enterprisedigitalworkplace.module.ws.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class RegisterUserRequest {

    private String nationalCode;

    private String username;

    private String firstName;

    private String lastName;

    @JsonProperty("Password")
    private String password;

    private boolean enabled;
}
