package ir.fava.enterprisedigitalworkplace.module.user.service;

import ir.fava.enterprisedigitalworkplace.jpa.FilterEntity;
import ir.fava.enterprisedigitalworkplace.module.user.dao.OrganizationDao;
import ir.fava.enterprisedigitalworkplace.module.user.dao.RoleDao;
import ir.fava.enterprisedigitalworkplace.module.user.dao.UserDao;
import ir.fava.enterprisedigitalworkplace.module.user.model.Organization;
import ir.fava.enterprisedigitalworkplace.module.user.model.Role;
import ir.fava.enterprisedigitalworkplace.module.user.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {


    @Autowired
    RoleDao roleDao;

    @Autowired
    OrganizationDao organizationDao;

    @Autowired
    UserDao userDao;

    public List<Users> getUsersByAction(String action) {

        return userDao.findAll(FilterEntity.and(
                FilterEntity.equal("enabled", true),
                FilterEntity.in("posts.id", getPostsByAction(action).stream().map(Organization::getId).collect(Collectors.toList()))
        ).getSpecification());
    }

    public List<Role> getRolesByAction(String action) {
        List<Role> roles = roleDao.findAll(FilterEntity.and(
                FilterEntity.equal("deleted", false),
                FilterEntity.equal("enabled", true)
        ).getSpecification());

        return roles.stream().filter(role -> role.getActions() != null && role.getActions().contains(action)).collect(Collectors.toList());
    }

    public List<Organization> getPostsByAction(String action) {
        return organizationDao.findAll(FilterEntity.and(
                FilterEntity.equal("deleted", false),
                FilterEntity.equal("isPost", true),
                FilterEntity.in("roles.id", getRolesByAction(action).stream().map(Role::getId).collect(Collectors.toList()))
        ).getSpecification());
    }
}
