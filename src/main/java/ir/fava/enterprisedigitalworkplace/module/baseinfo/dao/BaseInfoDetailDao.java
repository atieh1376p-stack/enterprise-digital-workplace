package ir.fava.enterprisedigitalworkplace.module.baseinfo.dao;

import ir.fava.enterprisedigitalworkplace.module.baseinfo.model.BaseInfo;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.model.BaseInfoDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface BaseInfoDetailDao extends JpaRepository<BaseInfoDetail, Integer>, JpaSpecificationExecutor<BaseInfoDetail> {

    BaseInfoDetail getByBaseInfoAndCodeAndDeleted(BaseInfo baseInfo, String code, boolean deleted);

}
