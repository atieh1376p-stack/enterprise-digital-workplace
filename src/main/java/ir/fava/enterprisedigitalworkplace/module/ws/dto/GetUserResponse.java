package ir.fava.enterprisedigitalworkplace.module.ws.dto;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class GetUserResponse {

    private String guId;

    private String nationalCode;

    private String username;

    private String firstName;

    private String lastName;
}
