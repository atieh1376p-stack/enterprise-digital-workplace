package ir.fava.enterprisedigitalworkplace.module.user.model;

import ir.fava.enterprisedigitalworkplace.audit.AuditInfo;
import lombok.Data;
import lombok.experimental.Accessors;
import org.hibernate.envers.Audited;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "Organization")
@Audited
@Data
@Accessors(chain = true)
public class Organization extends AuditInfo {

    @Id
    @Column(name = "Id", length = 50)
    private String id;

    @Column(name = "title", length = 250)
    private String title;

    @Column(name = "Deleted")
    private boolean deleted = false;

    @Column(name = "parent", length = 50)
    private String parent;

    @Column(name = "IsPost")
    private Boolean isPost = false;

    @ManyToMany(cascade = {CascadeType.ALL})
    @JoinTable(
            name = "PostRoleMembership",
            joinColumns = {@JoinColumn(name = "PostId")},
            inverseJoinColumns = {@JoinColumn(name = "RoleId")}
    )
    private Set<Role> roles;
}
