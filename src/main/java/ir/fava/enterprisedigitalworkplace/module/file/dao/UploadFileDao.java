package ir.fava.enterprisedigitalworkplace.module.file.dao;

import ir.fava.enterprisedigitalworkplace.module.file.model.UploadFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface UploadFileDao extends JpaRepository<UploadFile, String>, JpaSpecificationExecutor {

}
