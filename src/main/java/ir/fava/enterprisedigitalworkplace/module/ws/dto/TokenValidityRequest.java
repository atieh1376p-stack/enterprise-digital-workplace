package ir.fava.enterprisedigitalworkplace.module.ws.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class TokenValidityRequest {

    @JsonProperty("Token")
    private String token;
}
