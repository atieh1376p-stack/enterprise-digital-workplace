package ir.fava.enterprisedigitalworkplace.module.setting.dao;

import ir.fava.enterprisedigitalworkplace.module.setting.model.Setting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface SettingDao extends JpaRepository<Setting, String>, JpaSpecificationExecutor {
}
