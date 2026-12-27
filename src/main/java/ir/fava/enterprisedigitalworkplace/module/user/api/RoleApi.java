package ir.fava.enterprisedigitalworkplace.module.user.api;


import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.fava.enterprisedigitalworkplace.EnterpriseDigitalWorkplaceApplication;
import ir.fava.enterprisedigitalworkplace.jpa.FilterEntity;
import ir.fava.enterprisedigitalworkplace.module.user.dao.RoleDao;
import ir.fava.enterprisedigitalworkplace.module.user.dto.RoleDto;
import ir.fava.enterprisedigitalworkplace.module.user.dto.TreeViewItem;
import ir.fava.enterprisedigitalworkplace.module.user.model.Role;
import ir.fava.enterprisedigitalworkplace.module.user.service.UserAction;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = EnterpriseDigitalWorkplaceApplication.API_PREFIX + "role/")
@SecurityRequirement(name = EnterpriseDigitalWorkplaceApplication.SWAGGER_SECURITY_SCHEMA_NAME)
public class RoleApi {

    @Autowired
    RoleDao roleDao;

    @Autowired
    UserAction userAction;

    @GetMapping("list")
    public Page<Role> getList(@RequestParam(required = false) String query, Pageable pageable) {
        FilterEntity entity = FilterEntity.and(FilterEntity.equal("deleted", false));
        if (query != null && !query.isEmpty()) entity.add(FilterEntity.contains("title", query));

        return roleDao.findAll(entity.getSpecification(), pageable);

    }

    @PostMapping("save")
    public boolean save(@RequestBody RoleDto request) throws Exception {

        Role entity = StringUtils.isEmpty(request.getId()) ?
                new Role().setId(UUID.randomUUID().toString()) :
                roleDao.getById(request.getId());
        entity.setTitle(request.getTitle())
                .setEnabled(request.isEnabled()).setActions(request.getActions());
        roleDao.save(entity);
        return true;
    }

    @PostMapping("delete")
    public boolean delete(@RequestParam String id) throws Exception {
        Role group = roleDao.getById(id);
        group.setDeleted(true);
        roleDao.save(group);
        return true;
    }

    @GetMapping("action-tree")
    public List<TreeViewItem> getActionTree(@RequestParam(required = false) String query, @RequestParam(defaultValue = "true") boolean includePost) {
        return userAction.getActionsTree();
    }

}
