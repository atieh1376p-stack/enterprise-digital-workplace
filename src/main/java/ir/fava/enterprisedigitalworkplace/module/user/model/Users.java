package ir.fava.enterprisedigitalworkplace.module.user.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import ir.fava.enterprisedigitalworkplace.audit.AuditInfo;
import lombok.Data;
import lombok.experimental.Accessors;
import org.hibernate.envers.Audited;

import jakarta.persistence.*;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
@Table(name = "Users", indexes = {
        @Index(name = "users_idx_username", columnList = "Username")
})
@Audited
@Data
@Accessors(chain = true)
public class Users extends AuditInfo {

    @Id
    @Column(name = "Id", length = 50)
    private String id;

    @Column(name = "Username", length = 150)
    private String username;

    @Column(name = "FirstName", length = 150)
    private String firstName;

    @Column(name = "LastName", length = 150)
    private String lastName;

    @Column(name = "NationalCode", length = 15)
    private String nationalCode;

    @Basic
    @Column(name = "Password", length = 500)
    @JsonIgnore
    private String password;

    @ManyToMany(cascade = {CascadeType.ALL})
    @JoinTable(
            name = "UserPost",
            joinColumns = {@JoinColumn(name = "UserId")},
            inverseJoinColumns = {@JoinColumn(name = "OrganizationId")}
    )
    private Set<Organization> posts;

    @Transient
    private List<String> actions;

    @Column(name = "Enabled")
    private boolean enabled;

    @Column(name = "IsAdmin")
    private Boolean isAdmin;

    @Transient
    private String fullName;

    @ManyToOne
    @JoinColumn(name = "CurrentPost")
    private Organization currentPost;

//    public List<String> getActions() {
//        if (actions == null)
//            actions = getPosts().stream().filter(o -> !o.isDeleted()).map(Organization::getRoles).flatMap(Collection::stream).filter(role -> !role.isDeleted() && role.isEnabled()).map(Role::getActions).flatMap(Collection::stream).collect(Collectors.toList());
//        return actions;
//    }

    public List<String> getActions() {
        if (actions == null)
            actions = getCurrentPost() == null ? Collections.EMPTY_LIST : getCurrentPost().getRoles().stream().filter(role -> !role.isDeleted() && role.isEnabled()).map(Role::getActions).flatMap(Collection::stream).collect(Collectors.toList());
        return actions;
    }

    public String getFullName() {
        fullName = getFirstName() + " " + getLastName();
        return fullName;
    }

    public boolean hasRole(String role) {
        return getActions().contains(role);
    }

    public Organization getCurrentPost() {
        if (currentPost == null) currentPost = getPosts() == null ? null : getPosts().stream().findFirst().orElse(null);
        else if (getPosts() != null && !getPosts().stream().filter(organization -> organization.getId().equals(currentPost.getId())).findAny().isPresent()) currentPost = null;
        return currentPost;
    }

    @Column(name = "Ad_Object_Guid", length = 36)
    private String adObjectGuid;

    @Column(name = "Ad_Domain", length = 150)
    private String adDomain;
}
