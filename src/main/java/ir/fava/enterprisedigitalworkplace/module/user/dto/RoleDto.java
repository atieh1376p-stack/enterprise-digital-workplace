package ir.fava.enterprisedigitalworkplace.module.user.dto;

import ir.fava.enterprisedigitalworkplace.audit.AuditInfo;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class RoleDto extends AuditInfo {

    private String id;

    private String title;

    private List<String> actions;

    private boolean enabled;

}
