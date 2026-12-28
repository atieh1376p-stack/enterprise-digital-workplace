package ir.fava.enterprisedigitalworkplace.module.user.model;

import ir.fava.enterprisedigitalworkplace.audit.AuditInfo;
import ir.fava.enterprisedigitalworkplace.jpa.converter.StringListConverter;
import lombok.Data;
import lombok.experimental.Accessors;
import org.hibernate.envers.Audited;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "Role", indexes = {

})
@Audited
@Data
@Accessors(chain = true)
public class Role extends AuditInfo {

    @Id
    @Column(name = "Id", length = 50)
    private String id;

    @Column(name = "Title", length = 250)
    private String title;

    @Column(name = "Actions", length = 4000)
    @Convert(converter = StringListConverter.class)
    private List<String> actions;

    @Column(name = "Enabled")
    private boolean enabled = true;

    @Column(name = "Deleted")
    private boolean deleted = false;

}
