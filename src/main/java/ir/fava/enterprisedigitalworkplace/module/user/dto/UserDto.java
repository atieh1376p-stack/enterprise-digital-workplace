package ir.fava.enterprisedigitalworkplace.module.user.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class UserDto {

    private String id;

    private String username;

    private List<String> posts;

    private String firstName;

    private String lastName;

    private Boolean enabled;

    private Boolean isAdmin;

    private String password;
}
