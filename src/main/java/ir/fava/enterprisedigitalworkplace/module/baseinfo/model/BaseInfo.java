package ir.fava.enterprisedigitalworkplace.module.baseinfo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import ir.fava.enterprisedigitalworkplace.audit.AuditInfo;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.envers.Audited;

import jakarta.persistence.*;

@Entity
@Audited
@Table(name = "BaseInfo", indexes = {
        @Index(name = "IDX_BaseInfo_ParentId", columnList = "ParentId"),
        @Index(name = "IDX_BaseInfo_Code", columnList = "Code"),
        @Index(name = "IDX_BaseInfo_Title", columnList = "Title"),
        @Index(name = "IDX_BaseInfo_Deleted", columnList = "Deleted"),
})
@Data
@Accessors(chain = true)
@NoArgsConstructor
@Cacheable
@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class BaseInfo extends AuditInfo {

    @Id
    @Column(name = "Id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonIgnore
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "ParentId")
    private BaseInfo parent;

    @Transient
    private String parentCode;

    @Transient
    private String parentTitle;

    @Column(name = "Title", length = 300)
    private String title;

    @Column(name = "Code", length = 200)
    private String code;

    @Column(name = "Deleted")
    @JsonIgnore
    private Boolean deleted = false;


    public String getParentCode() {
        if (getParent() != null) parentCode = getParent().getCode();
        return parentCode;
    }

    public String getParentTitle() {
        if (getParent() != null) parentTitle = getParent().getTitle();
        return parentTitle;
    }

}
