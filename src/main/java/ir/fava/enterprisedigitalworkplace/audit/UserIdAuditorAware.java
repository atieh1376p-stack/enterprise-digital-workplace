package ir.fava.enterprisedigitalworkplace.audit;

import ir.fava.enterprisedigitalworkplace.module.user.model.Users;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UserIdAuditorAware implements AuditorAware<String> {

    @Override
    public Optional<String> getCurrentAuditor() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || authentication.getPrincipal() == null) return Optional.empty();
        if (authentication.getPrincipal() instanceof Users) {
            Users account = (Users) authentication.getPrincipal();
            return Optional.of(account.getId());
        }
        return Optional.empty();
    }
}
