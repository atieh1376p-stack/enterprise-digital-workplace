package ir.fava.enterprisedigitalworkplace.module.baseinfo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import ir.fava.enterprisedigitalworkplace.audit.AuditInfo;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.envers.Audited;

import jakarta.persistence.*;

@Entity
@Audited
@Table(name = "BaseInfoDetail", indexes = {
        @Index(name = "IDX_BaseInfoDetail_BaseInfoId", columnList = "BaseInfoId"),
        @Index(name = "IDX_BaseInfoDetail_ParentId", columnList = "ParentId"),
        @Index(name = "IDX_BaseInfoDetail_Code", columnList = "Code"),
        @Index(name = "IDX_BaseInfoDetail_Title", columnList = "Title"),
        @Index(name = "IDX_BaseInfoDetail_Deleted", columnList = "Deleted"),
})
@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
@Cacheable
@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class BaseInfoDetail extends AuditInfo {

    @Id
    @Column(name = "Id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonIgnore
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "BaseInfoId")
    @JsonIgnore
    private BaseInfo baseInfo;

    @Transient
    private Integer baseInfoId;

    @Column(name = "Title", length = 2000)
    private String title;

    @Column(name = "EnTitle", length = 2000)
    private String enTitle;

    @Column(name = "Code", length = 200)
    private String code;

    @Column(name = "Value", length = 2000)
    private String value;

    @ManyToOne
    @JoinColumn(name = "ParentId")
    @JsonIgnore
    private BaseInfoDetail parent;

    @Transient
    private String parentCode;

    @Column(name = "Deleted")
    @JsonIgnore
    private Boolean deleted = false;

    public Integer getBaseInfoId() {
        baseInfoId = getBaseInfo() == null ? null : getBaseInfo().getId();
        return baseInfoId;
    }

    public String getParentCode() {
        if (getParent() != null) parentCode = getParent().getCode();
        return parentCode;
    }

}
