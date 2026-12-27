package ir.fava.enterprisedigitalworkplace.module.file.dto;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class AttachmentFile {

    private String id;

    private String name;

    private String type;

    private String content;

    private Long size;
}
