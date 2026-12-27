package ir.fava.enterprisedigitalworkplace.module.user.dto;

import ir.fava.enterprisedigitalworkplace.module.baseinfo.dto.BaseInfoOption;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class TreeViewItem extends BaseInfoOption {

    private String parentId;

    private Boolean isPost;


}