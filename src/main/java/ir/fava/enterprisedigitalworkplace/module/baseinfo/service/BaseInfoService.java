package ir.fava.enterprisedigitalworkplace.module.baseinfo.service;


import ir.fava.enterprisedigitalworkplace.jpa.FilterEntity;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.annotation.BaseInfoField;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.dao.BaseInfoDao;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.dao.BaseInfoDetailDao;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.model.BaseInfo;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.model.BaseInfoDetail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.*;
import java.util.stream.Collectors;

@Service
@CacheConfig(cacheManager = "baseInfoCacheManager")
public class BaseInfoService {

    private final Map<Class, List<Field>> classBaseInfoFieldsMap = new LinkedHashMap<>();

    @Autowired
    BaseInfoDao baseInfoDao;

    @Autowired
    BaseInfoDetailDao baseInfoDetailDao;

    @Autowired
    BaseInfoService baseInfoService;

    @Cacheable("cache.base.info")
    public BaseInfo getBaseInfoByCode(String code) {
        return baseInfoDao.getByCodeAndDeleted(code, false);
    }

    @Cacheable("cache.base.info.detail")
    public BaseInfoDetail getBaseInfoDetailByBaseInfoCodeAndCode(String baseInfoCode, String code) {
        BaseInfo baseInfo = baseInfoService.getBaseInfoByCode(baseInfoCode);
        if (baseInfo == null) return null;
        return baseInfoDetailDao.getByBaseInfoAndCodeAndDeleted(baseInfo, code, false);
    }

    public List<BaseInfoDetail> getBaseInfoDetails(String baseInfoCode) {
        BaseInfo baseInfo = baseInfoService.getBaseInfoByCode(baseInfoCode);
        if (baseInfo == null) return Collections.emptyList();
        return baseInfoDetailDao.findAll(FilterEntity.and(FilterEntity.equal("deleted", false),
                FilterEntity.equal("baseInfoId", baseInfo.getId())).getSpecification());
    }

    public BaseInfoDetail getBaseInfoDetail(String baseInfoCode, String baseInfoDetailCode) {
        BaseInfo baseInfo = baseInfoService.getBaseInfoByCode(baseInfoCode);
        if (baseInfo == null) return null;
        List<BaseInfoDetail> temp = baseInfoDetailDao.findAll(FilterEntity.and(FilterEntity.equal("deleted", false),
                FilterEntity.equal("code", baseInfoDetailCode),
                FilterEntity.equal("baseInfo", baseInfo)).getSpecification());
        return temp.isEmpty() ? null : temp.get(0);
    }

    public void translateBaseInfoFields(Object entity) {

        List<Field> fields;
        if (classBaseInfoFieldsMap.containsKey(entity.getClass()))
            fields = classBaseInfoFieldsMap.get(entity.getClass());
        else {
            fields = Arrays.asList(entity.getClass().getDeclaredFields()).stream().filter(field -> field.isAnnotationPresent(BaseInfoField.class)).collect(Collectors.toList());
            classBaseInfoFieldsMap.put(entity.getClass(), fields);
        }

        for (Field field : fields) {
            try {
                BaseInfoField tField = field.getAnnotation(BaseInfoField.class);
                Field idField = entity.getClass().getDeclaredField(tField.codeField());
                idField.setAccessible(true);
                field.setAccessible(true);

                Object idFieldValue = idField.get(entity);
                if (idFieldValue == null) continue;

                if (idFieldValue instanceof String) {
                    BaseInfoDetail baseInfoDetail = baseInfoService.getBaseInfoDetailByBaseInfoCodeAndCode(tField.baseInfoCode(), String.valueOf(idFieldValue));
                    if (baseInfoDetail != null) {
                        field.set(entity, baseInfoDetail.getTitle());
                    }
                } else if (idFieldValue instanceof Collection) {
                    List<String> titles = new LinkedList<>();
                    for (Object o : ((Collection) idFieldValue)) {
                        BaseInfoDetail baseInfoDetail = baseInfoService.getBaseInfoDetailByBaseInfoCodeAndCode(tField.baseInfoCode(), String.valueOf(o));
                        if (baseInfoDetail != null) {
                            titles.add(baseInfoDetail.getTitle());
                        }
                    }
                    field.set(entity, titles);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }

}
