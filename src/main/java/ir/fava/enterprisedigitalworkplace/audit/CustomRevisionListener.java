package ir.fava.enterprisedigitalworkplace.audit;

import ir.fava.enterprisedigitalworkplace.module.user.model.Users;
import org.hibernate.envers.RevisionListener;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;


public class CustomRevisionListener implements RevisionListener, ApplicationContextAware {

    @Override
    public void newRevision(Object revisionEntity) {

        CustomRevisionEntity customRevisionEntity = (CustomRevisionEntity) revisionEntity;
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || authentication.getPrincipal() == null) return;
        if (authentication.getPrincipal() instanceof Users) {
            Users account = (Users) authentication.getPrincipal();
            customRevisionEntity.setUserId(account.getId());
        }

    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
//        userService = applicationContext.getBean(UserService.class);
    }

}
