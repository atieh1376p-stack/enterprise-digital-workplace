package ir.fava.enterprisedigitalworkplace.module.user.api;


import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.fava.enterprisedigitalworkplace.EnterpriseDigitalWorkplaceApplication;
import ir.fava.enterprisedigitalworkplace.doc.ApiPageable;
import ir.fava.enterprisedigitalworkplace.jpa.FilterEntity;
import ir.fava.enterprisedigitalworkplace.module.common.ApiResponse;
import ir.fava.enterprisedigitalworkplace.module.user.dao.OrganizationDao;
import ir.fava.enterprisedigitalworkplace.module.user.dao.UserDao;
import ir.fava.enterprisedigitalworkplace.module.user.dto.UserDto;
import ir.fava.enterprisedigitalworkplace.module.user.model.Organization;
import ir.fava.enterprisedigitalworkplace.module.user.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.PostConstruct;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = EnterpriseDigitalWorkplaceApplication.API_PREFIX + "user/")
@SecurityRequirement(name = EnterpriseDigitalWorkplaceApplication.SWAGGER_SECURITY_SCHEMA_NAME)
public class UserApi {

    @Autowired
    UserDao userDao;

    @Autowired
    OrganizationDao organizationDao;

    @Autowired
    PasswordEncoder passwordEncoder;

    public static void main(String[] args) {
        System.out.println(new BCryptPasswordEncoder().encode("admin"));
    }

    @PostConstruct
    public void init() {
        Optional<Users> users = userDao.findOne(FilterEntity.and(FilterEntity.equal("username", "admin")).getSpecification());
        if (!users.isPresent())
            userDao.save(new Users().setId(UUID.randomUUID().toString()).setUsername("admin").setPassword(passwordEncoder.encode("admin")).setFirstName("admin").setFirstName("admin").setEnabled(true));
    }

//    @GetMapping("get-one")
//    public ResponseEntity getOne(@RequestParam String username) {
//        Optional<UserDto> user = userService.getUserByUsername(username);
//        if(!user.isPresent()) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("نام کاربری درخواست داده شده، وجود ندارد");
//        return ResponseEntity.ok(user.get());
//    }

    @GetMapping("list")
    @ApiPageable
    public Page<Users> getList(@RequestParam(required = false) String query, @Parameter(hidden = true) Pageable pageable) {
        if (query != null && !query.isEmpty())
            return userDao.findAll(FilterEntity.or(FilterEntity.contains("firstName", query),
                    FilterEntity.contains("lastName", query),
                    FilterEntity.contains("username", query)).getSpecification(), pageable);
        return userDao.findAll(pageable);
    }

    @PostMapping("save")
    public ResponseEntity save(@RequestBody UserDto userDto) {

        Set<Organization> organizations = userDto.getPosts() == null ? null :
                (Set<Organization>) organizationDao.findAll(FilterEntity.and(FilterEntity.in("id", userDto.getPosts()),
                        FilterEntity.equal("isPost", true)).getSpecification()).stream().collect(Collectors.toSet());

        if (userDto.getId() == null || userDto.getId().isEmpty()) {
            Optional<Users> usersOptional = userDao.findOne(FilterEntity.and(FilterEntity.equal("username", userDto.getUsername())).getSpecification());
            if (usersOptional.isPresent())
                return ResponseEntity.badRequest().body(ApiResponse.error("نام کاربری تکراری است."));
            Users users = new Users().setId(UUID.randomUUID().toString())
                    .setUsername(userDto.getUsername())
                    .setFirstName(userDto.getFirstName())
                    .setLastName(userDto.getLastName())
                    .setEnabled(userDto.getEnabled())
                    .setPosts(organizations)
                    .setIsAdmin(userDto.getIsAdmin())
                    .setPassword(passwordEncoder.encode(userDto.getPassword()));

            userDao.save(users);

            return ResponseEntity.ok(ApiResponse.success(users));
        } else {
            Optional<Users> usersOptional = userDao.findById(userDto.getId());
            if (!usersOptional.isPresent())
                return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(ApiResponse.error());
            usersOptional.get().setFirstName(userDto.getFirstName())
                    .setLastName(userDto.getLastName())
                    .setEnabled(userDto.getEnabled())
                    .setIsAdmin(userDto.getIsAdmin())
                    .setPosts(organizations)
            ;
            userDao.save(usersOptional.get());
            return ResponseEntity.ok(ApiResponse.success(usersOptional.get()));
        }
    }
}
