package ir.fava.enterprisedigitalworkplace.security.jwt.model;

import ir.fava.enterprisedigitalworkplace.audit.AuditInfo;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
public class SecurityRefreshToken extends AuditInfo {

    @Column(name = "Id")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Basic
    @Column(name = "RefreshToken", length = 1500)
    private String refreshToken;

    @Basic
    @Column(name = "UserId", length = 100)
    private String userId;

    @Basic
    @Column
    private Date expiryDate;
}
