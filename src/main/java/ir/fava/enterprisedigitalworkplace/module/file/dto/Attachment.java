package ir.fava.enterprisedigitalworkplace.module.file.dto;

import ir.fava.enterprisedigitalworkplace.module.baseinfo.annotation.BaseInfoEntity;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.annotation.BaseInfoField;
import lombok.Data;

import java.util.List;

@Data
@BaseInfoEntity
public class Attachment {

    private String type;

    @BaseInfoField(baseInfoCode = "attachment-type", codeField = "type")
    private String typeTitle;

    private List<AttachmentFile> file;
}
