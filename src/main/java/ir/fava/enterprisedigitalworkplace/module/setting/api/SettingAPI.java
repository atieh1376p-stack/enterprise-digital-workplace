package ir.fava.enterprisedigitalworkplace.module.setting.api;


import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.fava.enterprisedigitalworkplace.EnterpriseDigitalWorkplaceApplication;
import ir.fava.enterprisedigitalworkplace.doc.ApiPageable;
import ir.fava.enterprisedigitalworkplace.jpa.FilterEntity;
import ir.fava.enterprisedigitalworkplace.module.common.ApiResponse;
import ir.fava.enterprisedigitalworkplace.module.setting.dao.SettingDao;
import ir.fava.enterprisedigitalworkplace.module.setting.dto.SettingDto;
import ir.fava.enterprisedigitalworkplace.module.setting.enums.SettingType;
import ir.fava.enterprisedigitalworkplace.module.setting.model.Setting;
import lombok.Synchronized;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@RestController
@RequestMapping(value = EnterpriseDigitalWorkplaceApplication.API_PREFIX + "setting/")
@SecurityRequirement(name = EnterpriseDigitalWorkplaceApplication.SWAGGER_SECURITY_SCHEMA_NAME)
public class SettingAPI {


    @Autowired
    SettingDao settingDao;

    @GetMapping(value = "list")
    @ApiPageable
    public List<Setting> list(@RequestParam SettingType type) {
        return settingDao.findAll(FilterEntity.and(FilterEntity.equal("type", type)).getSpecification());
    }

    @GetMapping(value = "get")
    public Setting get(@RequestParam SettingType type, @RequestParam String code) {
        return (Setting) settingDao.findOne(FilterEntity.and(FilterEntity.equal("type", type), FilterEntity.equal("code", code)).getSpecification())
                .orElse(new Setting());
    }

    @PostMapping(value = "save")
    @Synchronized
    @Transactional
    public ApiResponse save(@RequestBody SettingDto settingDto) {

        Setting setting = (Setting) settingDao.findOne(FilterEntity.and(
                FilterEntity.equal("type", settingDto.getType()),
                FilterEntity.equal("code", settingDto.getCode()))
                .getSpecification())
                .orElse(new Setting().setId(UUID.randomUUID().toString()).setCode(settingDto.getCode()).setType(settingDto.getType()));

        setting.setValue(settingDto.getValue());
        settingDao.save(setting);

        return ApiResponse.success(setting);
    }

    @PostMapping(value = "delete")
    @Synchronized
    @Transactional
    public ApiResponse delete(@RequestParam SettingType type, @RequestParam String code) {

        Optional<Setting> setting = settingDao.findOne(FilterEntity.and(
                FilterEntity.equal("type", type),
                FilterEntity.equal("code", code))
                .getSpecification());

        if (setting.isPresent()) settingDao.delete(setting.get());

        return ApiResponse.success();
    }


}
