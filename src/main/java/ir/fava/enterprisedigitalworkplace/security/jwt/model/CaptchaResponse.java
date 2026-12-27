package ir.fava.enterprisedigitalworkplace.security.jwt.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

@Data
@Accessors(chain = true)
public class CaptchaResponse {

    private String guid;

    private String img;

    @JsonIgnore
    private String text;

    @JsonIgnore
    private Date createdDate;
}
