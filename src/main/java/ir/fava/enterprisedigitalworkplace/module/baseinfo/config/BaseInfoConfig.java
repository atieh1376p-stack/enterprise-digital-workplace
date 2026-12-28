package ir.fava.enterprisedigitalworkplace.module.baseinfo.config;

import ir.fava.enterprisedigitalworkplace.module.baseinfo.annotation.BaseInfoEntity;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.annotation.BaseInfoField;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.dao.BaseInfoDao;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.model.BaseInfo;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.service.BaseInfoService;
import org.reflections.Reflections;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cache.CacheManager;
import org.springframework.cache.concurrent.ConcurrentMapCache;
import org.springframework.cache.support.SimpleCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import jakarta.annotation.PostConstruct;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Set;

@Configuration
public class BaseInfoConfig implements WebMvcConfigurer {

    @Autowired
    BaseInfoDao baseInfoDao;

    @Autowired
    private BaseInfoService baseInfoService;

    @Bean
    @Qualifier("baseInfoCacheManager")
    public CacheManager baseInfoCacheManager() {
        SimpleCacheManager cacheManager = new SimpleCacheManager();
        cacheManager.setCaches(Arrays.asList(
                new ConcurrentMapCache("cache.base.info"),
                new ConcurrentMapCache("cache.base.info.detail")
        ));
        return cacheManager;
    }

    @PostConstruct
    public void init() {
        Reflections reflections = new Reflections("ir");
        Set<Class<?>> classes = reflections.getTypesAnnotatedWith(BaseInfoEntity.class);
        for (Class<?> aClass : classes) {
            for (Field field : aClass.getDeclaredFields()) {
                if (field.isAnnotationPresent(BaseInfoField.class)) {
                    BaseInfoField baseInfoField = field.getAnnotation(BaseInfoField.class);
                    BaseInfo baseInfo = baseInfoService.getBaseInfoByCode(baseInfoField.baseInfoCode());
                    if (baseInfo == null) {
                        baseInfo = new BaseInfo().setCode(baseInfoField.baseInfoCode())
                                .setTitle(baseInfoField.baseInfoCode());
                        baseInfoDao.save(baseInfo);
                    }
                }
            }
        }

    }
}