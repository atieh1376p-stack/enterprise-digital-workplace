package ir.fava.enterprisedigitalworkplace.module.baseinfo.config;


import ir.fava.enterprisedigitalworkplace.module.baseinfo.annotation.BaseInfoEntity;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.model.BaseInfo;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.service.BaseInfoService;
import org.hibernate.event.service.spi.EventListenerRegistry;
import org.hibernate.event.spi.EventType;
import org.hibernate.event.spi.PostLoadEvent;
import org.hibernate.event.spi.PostLoadEventListener;
import org.hibernate.internal.SessionFactoryImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManager;

@Component
class BaseInfoInterceptor implements PostLoadEventListener {

    @Autowired
    EntityManager entityManager;

    @Autowired
    BaseInfoService baseInfoService;

    @PostConstruct
    private void init() {
        SessionFactoryImpl sessionFactory = entityManager.getEntityManagerFactory().unwrap(SessionFactoryImpl.class);
        EventListenerRegistry registry = sessionFactory.getServiceRegistry().getService(EventListenerRegistry.class);
        registry.getEventListenerGroup(EventType.POST_LOAD).appendListener(this);
    }

    @Override
    public void onPostLoad(PostLoadEvent postLoadEvent) {
        if (postLoadEvent.getEntity().getClass().isAnnotationPresent(BaseInfoEntity.class)) {
            baseInfoService.translateBaseInfoFields(postLoadEvent.getEntity());
        }
        if (postLoadEvent.getEntity() instanceof BaseInfo) {
            BaseInfo info = (BaseInfo) postLoadEvent.getEntity();
            if (info.getParent() != null && info.getParent().getId() == info.getId()) {
                info.getParent().setParent(new BaseInfo().setId(info.getId()).setTitle(info.getTitle()).setCode(info.getCode()));
            }
        }

    }

}
