package ir.fava.enterprisedigitalworkplace.module.baseinfo.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class BaseInfoOption {

    private String code;

    private String title;

    private String value;

    private String parentCode;

    private List<BaseInfoOption> children;

    private boolean disabled = false;

}
