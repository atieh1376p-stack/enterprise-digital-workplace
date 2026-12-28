package ir.fava.enterprisedigitalworkplace.module.file.model;


import ir.fava.enterprisedigitalworkplace.audit.AuditInfo;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "UploadFile", indexes = {})
@Data
@Accessors(chain = true)
public class UploadFile extends AuditInfo {

    @Id
    @Column(name = "Id", length = 50)
    private String id;

    @Column(name = "OriginalFileName", length = 500)
    private String originalFileName;

    @Column(name = "Size")
    private Long size;

    @Column(name = "Extension", length = 50)
    private String extension;

    @Column(name = "ContentType", length = 400)
    private String contentType;

    @Column(name = "Deleted")
    private Boolean deleted = false;

    @Column(name = "RowIndex")
    private Integer rowIndex;

    @Column(name = "Content", length = Integer.MAX_VALUE)
    private byte[] Content;

}
