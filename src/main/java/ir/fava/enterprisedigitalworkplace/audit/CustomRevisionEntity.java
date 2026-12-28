package ir.fava.enterprisedigitalworkplace.audit;

import lombok.Data;
import org.hibernate.envers.DefaultRevisionEntity;
import org.hibernate.envers.RevisionEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
@RevisionEntity(CustomRevisionListener.class)
@Data
public class CustomRevisionEntity extends DefaultRevisionEntity {

    @Column(name = "UserId", length = 50)
    private String userId;
}
