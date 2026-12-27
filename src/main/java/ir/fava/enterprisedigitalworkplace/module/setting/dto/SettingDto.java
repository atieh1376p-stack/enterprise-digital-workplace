package ir.fava.enterprisedigitalworkplace.module.setting.dto;

import ir.fava.enterprisedigitalworkplace.audit.AuditInfo;
import ir.fava.enterprisedigitalworkplace.module.setting.enums.SettingType;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class SettingDto extends AuditInfo {

    private String code;

    private String value;

    private SettingType type;
}
