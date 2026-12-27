package ir.fava.enterprisedigitalworkplace.module.user.dao;

import ir.fava.enterprisedigitalworkplace.module.user.model.Organization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface OrganizationDao extends JpaRepository<Organization, String>, JpaSpecificationExecutor<Organization> {

}
