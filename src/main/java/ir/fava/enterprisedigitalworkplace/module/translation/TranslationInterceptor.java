package ir.fava.enterprisedigitalworkplace.module.translation;

import ir.fava.enterprisedigitalworkplace.module.translation.annotation.TranslationEntity;
import org.hibernate.event.service.spi.EventListenerRegistry;
import org.hibernate.event.spi.EventType;
import org.hibernate.event.spi.PostLoadEvent;
import org.hibernate.event.spi.PostLoadEventListener;
import org.hibernate.internal.SessionFactoryImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManager;

@Component
class TranslationInterceptor implements PostLoadEventListener {

    @Autowired
    EntityManager entityManager;

    @Autowired
    Translator translator;

    @PostConstruct
    private void init() {
        SessionFactoryImpl sessionFactory = entityManager.getEntityManagerFactory().unwrap(SessionFactoryImpl.class);
        EventListenerRegistry registry = sessionFactory.getServiceRegistry().getService(EventListenerRegistry.class);
        registry.getEventListenerGroup(EventType.POST_LOAD).appendListener(this);
    }

    @Override
    public void onPostLoad(PostLoadEvent postLoadEvent) {
        if (postLoadEvent.getEntity().getClass().getAnnotation(TranslationEntity.class) != null) {
            translator.translateEntityFields(postLoadEvent.getEntity(), LocaleContextHolder.getLocale());
        }

    }
}
