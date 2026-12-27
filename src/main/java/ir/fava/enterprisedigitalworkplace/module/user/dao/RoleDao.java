package ir.fava.enterprisedigitalworkplace.module.user.dao;

import ir.fava.enterprisedigitalworkplace.module.user.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface RoleDao extends JpaRepository<Role, String>, JpaSpecificationExecutor {
}
