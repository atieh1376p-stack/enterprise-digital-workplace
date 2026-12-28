package ir.fava.enterprisedigitalworkplace.audit;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import ir.fava.enterprisedigitalworkplace.util.DateUtil;
import lombok.Data;
import lombok.experimental.Accessors;
import org.hibernate.envers.Audited;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Transient;
import java.io.Serializable;
import java.util.Date;


@EntityListeners({AuditingEntityListener.class})
@MappedSuperclass
@JsonIgnoreProperties({"createdDate", "modifiedDate", "hibernateLazyInitializer"})
@Data
@Accessors(chain = true)
@Audited
public abstract class AuditInfo implements Serializable {

    @CreatedDate
    @Column(name = "CreatedDate", updatable = false, insertable = true)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSS")
    private Date createdDate;

    @LastModifiedDate
    @Column(name = "ModifiedDate")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSS")
    private Date modifiedDate;

    @CreatedBy
    @Column(name = "CreatedBy", updatable = false, insertable = true)
    private String createdBy;

    @LastModifiedBy
    @Column(name = "ModifiedBy")
    private String modifiedBy;

    @Transient
    private String persianCreatedDate;

    @Transient
    private String persianModifiedDate;

    public String getPersianCreatedDate() {

        if (createdDate != null && persianCreatedDate == null) {
            persianCreatedDate = DateUtil.getPersianDateString("yyyy/MM/dd", createdDate);
        }
        return persianCreatedDate;
    }

    public String getPersianModifiedDate() {

        if (modifiedDate != null && persianModifiedDate == null) {
            persianModifiedDate = DateUtil.getPersianDateString("yyyy/MM/dd", modifiedDate);
        }
        return persianModifiedDate;
    }


}
