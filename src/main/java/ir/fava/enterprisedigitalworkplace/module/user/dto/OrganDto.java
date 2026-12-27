package ir.fava.enterprisedigitalworkplace.module.user.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class OrganDto {

    private String id;

    private String title;

    private String parent;

    private String parentCode;

    private Boolean isPost;

    private List<String> roles;

    private List<OrganDto> children;

    public String getParentCode() {
        parentCode = parent;
        return parentCode;
    }
}
