package ir.fava.enterprisedigitalworkplace.module.baseinfo.dao;

import ir.fava.enterprisedigitalworkplace.module.baseinfo.model.BaseInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface BaseInfoDao extends JpaRepository<BaseInfo, Integer>, JpaSpecificationExecutor<BaseInfo> {

    BaseInfo getByCodeAndDeleted(String code, boolean deleted);

}
