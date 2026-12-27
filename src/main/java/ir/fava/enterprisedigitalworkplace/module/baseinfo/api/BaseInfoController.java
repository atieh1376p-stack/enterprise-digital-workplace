package ir.fava.enterprisedigitalworkplace.module.baseinfo.api;


import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.fava.enterprisedigitalworkplace.EnterpriseDigitalWorkplaceApplication;
import ir.fava.enterprisedigitalworkplace.doc.ApiPageable;
import ir.fava.enterprisedigitalworkplace.jpa.FilterEntity;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.dao.BaseInfoDao;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.model.BaseInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = EnterpriseDigitalWorkplaceApplication.API_PREFIX + "base-info/")
@SecurityRequirement(name = EnterpriseDigitalWorkplaceApplication.SWAGGER_SECURITY_SCHEMA_NAME)
public class BaseInfoController {

    @Autowired
    private BaseInfoDao baseInfoDao;


    @GetMapping(value = "list")
    @ApiPageable
    public Page<BaseInfo> getBaseInfos(@RequestParam(required = false) String query, @Parameter(hidden = true) Pageable pageable) {
        FilterEntity entity = FilterEntity.and(FilterEntity.equal("deleted", false));
        if (query != null && !query.isEmpty()) entity.add(FilterEntity.or(FilterEntity.contains("code", query), FilterEntity.contains("title", query)));
        Page<BaseInfo> infos = baseInfoDao.findAll(entity.getSpecification(), pageable);
        return infos;
    }

    @PostMapping(value = "save")
    @CacheEvict(cacheManager = "baseInfoCacheManager", value = "cache.base.info", allEntries = true)
    public BaseInfo saveBaseInfo(@RequestParam String title,
                                 @RequestParam String code,
                                 @RequestParam(required = false) String parentCode) throws Exception {
        BaseInfo entity = baseInfoDao.getByCodeAndDeleted(code, false);

        if (entity == null) {
            entity = new BaseInfo();
        }
        entity.setTitle(title);
        entity.setCode(code);
        if (parentCode != null) {
            BaseInfo parent = baseInfoDao.getByCodeAndDeleted(parentCode, false);
            entity.setParent(parent);
        } else entity.setParent(null);

        baseInfoDao.save(entity);
        if (entity.getParent() != null && entity.getParent().getId() == entity.getId()) {
            entity.getParent().setParent(new BaseInfo().setId(entity.getId()).setTitle(entity.getTitle()).setCode(entity.getCode()));
        }
        return entity;
    }

    @PostMapping(value = "delete")
    @CacheEvict(cacheManager = "baseInfoCacheManager", value = "cache.base.info", allEntries = true)
    public boolean delete(@RequestParam String code) throws Exception {
        BaseInfo entity = baseInfoDao.getByCodeAndDeleted(code, false);
        if (entity == null) return false;
        entity.setDeleted(true);
        baseInfoDao.save(entity);
        return true;
    }

}
