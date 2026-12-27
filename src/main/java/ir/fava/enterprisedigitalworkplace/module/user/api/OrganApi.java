package ir.fava.enterprisedigitalworkplace.module.user.api;


import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.fava.enterprisedigitalworkplace.EnterpriseDigitalWorkplaceApplication;
import ir.fava.enterprisedigitalworkplace.jpa.FilterEntity;
import ir.fava.enterprisedigitalworkplace.module.user.dao.OrganizationDao;
import ir.fava.enterprisedigitalworkplace.module.user.dao.RoleDao;
import ir.fava.enterprisedigitalworkplace.module.user.dto.OrganDto;
import ir.fava.enterprisedigitalworkplace.module.user.model.Organization;
import ir.fava.enterprisedigitalworkplace.module.user.model.Role;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = EnterpriseDigitalWorkplaceApplication.API_PREFIX + "organization/")
@SecurityRequirement(name = EnterpriseDigitalWorkplaceApplication.SWAGGER_SECURITY_SCHEMA_NAME)
public class OrganApi {

    @Autowired
    OrganizationDao organizationDao;

    @Autowired
    RoleDao roleDao;

    @GetMapping("tree")
    public List<OrganDto> getTree(@RequestParam(required = false) String query, @RequestParam(defaultValue = "true") boolean includePost) {
        FilterEntity entity = FilterEntity.and(FilterEntity.equal("deleted", false));
        if (query != null && !query.isEmpty()) entity.add(FilterEntity.contains("title", query));
        if (!includePost) entity.add(FilterEntity.equal("isPost", false));

        List<Organization> temp = organizationDao.findAll(entity.getSpecification(), Sort.by(Sort.Direction.DESC, "parent", "title"));

        Map<String, OrganDto> treeViewItemMap = new LinkedHashMap<>();
        Map<String, OrganDto> treeViewItemMap2 = new LinkedHashMap<>();
        for (Organization organization : temp) {
            treeViewItemMap.put(organization.getId(), new OrganDto().setId(organization.getId()).setIsPost(organization.getIsPost())
                    .setParent(organization.getParent()).setRoles(organization.getRoles().stream().map(Role::getId).collect(Collectors.toList()))
                    .setTitle(organization.getTitle()));
        }
        for (Organization userGroup : temp) {
            if (userGroup.getParent() == null)
                treeViewItemMap2.put(userGroup.getId(), treeViewItemMap.get(userGroup.getId()));
            else {
                OrganDto parent = treeViewItemMap.get(userGroup.getParent());
                if (parent.getChildren() == null) parent.setChildren(new LinkedList<>());
                parent.getChildren().add(treeViewItemMap.get(userGroup.getId()));
            }
        }
        return new LinkedList<>(treeViewItemMap2.values());
    }

    @GetMapping("list")
    public List<OrganDto> getList(@RequestParam(required = false) String query, @RequestParam(defaultValue = "true") boolean includePost) {
        FilterEntity entity = FilterEntity.and(FilterEntity.equal("deleted", false));
        if (query != null && !query.isEmpty()) entity.add(FilterEntity.contains("title", query));
        if (!includePost) entity.add(FilterEntity.equal("isPost", false));

        List<Organization> temp = organizationDao.findAll(entity.getSpecification(), Sort.by(Sort.Direction.ASC, "parent", "title"));

        return temp.stream().map(organization -> new OrganDto().setId(organization.getId()).setIsPost(organization.getIsPost())
                .setParent(organization.getParent()).setRoles(organization.getRoles().stream().map(Role::getId).collect(Collectors.toList()))
                .setTitle(organization.getTitle())).collect(Collectors.toList());
    }

    @PostMapping("save")
    public boolean saveGroup(@RequestBody OrganDto organDto) throws Exception {

        Organization group = StringUtils.isEmpty(organDto.getId()) ? new Organization().setId(UUID.randomUUID().toString()).setParent(organDto.getParent()).setIsPost(organDto.getIsPost()) :
                organizationDao.getById(organDto.getId());
        group.setTitle(organDto.getTitle());

        Set<Role> roles = !organDto.getIsPost() ? null :
                organDto.getRoles() == null ? null :
                        new HashSet<>(roleDao.findAll(FilterEntity.and(FilterEntity.equal("deleted", false), FilterEntity.in("id", organDto.getRoles())).getSpecification()));
        group.setRoles(roles);
        organizationDao.save(group);
        return true;
    }

    @PostMapping("delete")
    public boolean delete(@RequestParam String id) throws Exception {
        Organization group = organizationDao.getById(id);
        group.setDeleted(true);
        organizationDao.save(group);
        return true;
    }

}
