package ir.fava.enterprisedigitalworkplace.security.jwt.service.impl;

import ir.fava.enterprisedigitalworkplace.jpa.FilterEntity;
import ir.fava.enterprisedigitalworkplace.module.user.dao.UserDao;
import ir.fava.enterprisedigitalworkplace.module.user.model.Users;
import ir.fava.enterprisedigitalworkplace.security.jwt.UserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

@Service
public class JwtUserDetailsServiceImpl implements UserDetailsService, Serializable {

    private final UserDao userDao;

    @Autowired
    public JwtUserDetailsServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }


    //TODO: following will be wrong if doctor is patient too :)
    @Override
    public UserPrincipal loadUserByUsername(String username) throws UsernameNotFoundException {
        List<Users> user = userDao.findAll(FilterEntity.and(
                FilterEntity.equal("username", username),
                FilterEntity.equal("enabled", true)
        ).getSpecification());

        if (user.size() > 0)
            return UserPrincipal.create(user.get(0));

        throw new UsernameNotFoundException("User not found with mobile number: " + username);
    }
}
