package ir.fava.enterprisedigitalworkplace.module.user.api;


import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.fava.enterprisedigitalworkplace.EnterpriseDigitalWorkplaceApplication;
import ir.fava.enterprisedigitalworkplace.module.user.dao.OrganizationDao;
import ir.fava.enterprisedigitalworkplace.module.user.dao.UserDao;
import ir.fava.enterprisedigitalworkplace.module.user.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = EnterpriseDigitalWorkplaceApplication.API_PREFIX + "user/profile/")
@SecurityRequirement(name = EnterpriseDigitalWorkplaceApplication.SWAGGER_SECURITY_SCHEMA_NAME)
public class UserProfileApi {

    @Autowired
    UserDao userDao;

    @Autowired
    OrganizationDao organizationDao;

    @Autowired
    PasswordEncoder passwordEncoder;

    @PostMapping("change-post")
    public Users changePost(Authentication authentication, @RequestParam String postId) {
        Users users = (Users) authentication.getPrincipal();
        users.setCurrentPost(users.getPosts().stream().filter(organization -> organization.getId().equals(postId)).findFirst().orElse(null));
        Users entity = userDao.getById(users.getId());
        entity.setCurrentPost(users.getCurrentPost());
        userDao.save(entity);
        return users;
    }
}
