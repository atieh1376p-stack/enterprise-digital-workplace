package ir.fava.enterprisedigitalworkplace.module.setting.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import ir.fava.enterprisedigitalworkplace.audit.AuditInfo;
import ir.fava.enterprisedigitalworkplace.module.setting.enums.SettingType;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.envers.Audited;

import jakarta.persistence.*;

@Entity
@Audited
@Table(name = "Setting", indexes = {
})
@Data
@Accessors(chain = true)
@NoArgsConstructor
@Cacheable
@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Setting extends AuditInfo {

    @Id
    @Column(name = "Id")
    @JsonIgnore
    private String id;

    @Column(name = "Code")
    private String code;

    @Column(name = "Value", length = 3000)
    private String value;

    @Column(name = "Type", length = 100)
    @Enumerated(EnumType.STRING)
    private SettingType type;
}
