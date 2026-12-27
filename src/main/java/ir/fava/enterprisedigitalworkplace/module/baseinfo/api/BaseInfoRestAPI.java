package ir.fava.enterprisedigitalworkplace.module.baseinfo.api;


import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.ibm.icu.text.NumberFormat;
import com.ibm.icu.text.SimpleDateFormat;
import com.ibm.icu.util.ULocale;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.fava.enterprisedigitalworkplace.EnterpriseDigitalWorkplaceApplication;
import ir.fava.enterprisedigitalworkplace.jpa.FilterEntity;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.dao.BaseInfoDao;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.dao.BaseInfoDetailDao;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.dto.BaseInfoOption;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.dto.BaseInfoOptionMapper;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.model.BaseInfo;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.model.BaseInfoDetail;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.service.BaseInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;


@RestController
@RequestMapping(value = EnterpriseDigitalWorkplaceApplication.API_PREFIX)
@SecurityRequirement(name = EnterpriseDigitalWorkplaceApplication.SWAGGER_SECURITY_SCHEMA_NAME)
public class BaseInfoRestAPI {

    @Autowired
    BaseInfoDao baseInfoDao;

    @Autowired
    BaseInfoDetailDao baseInfoDetailDao;

    @Autowired
    BaseInfoService baseInfoService;

    @GetMapping(value = "vars")
    public List<BaseInfoOption> getBaseInfos() {
        return ((List<BaseInfo>) baseInfoDao.findAll(FilterEntity.and(FilterEntity.equal("deleted", false)).getSpecification()))
                .stream().map(o -> BaseInfoOptionMapper.INSTANCE.convert(o)).collect(Collectors.toList());
    }

    @GetMapping(value = "vars/{baseInfoCode}")
    public List<BaseInfoOption> getBaseInfoDetails(@PathVariable String baseInfoCode, @RequestParam(required = false) VarsMode mode, Sort sort) {
        BaseInfo baseInfo = baseInfoService.getBaseInfoByCode(baseInfoCode);
        if (baseInfo == null) return Collections.emptyList();
        FilterEntity specification = FilterEntity.and(
                FilterEntity.equal("deleted", false),
                FilterEntity.equal("baseInfo", baseInfo)
        );
        List<BaseInfoOption> list = ((List<BaseInfoDetail>) baseInfoDetailDao.findAll(specification.getSpecification(), sort == null ? Sort.unsorted() : sort))
                .stream().map(o -> BaseInfoOptionMapper.INSTANCE.convert(o)).collect(Collectors.toList());

        if (mode == null || VarsMode.LIST.equals(mode)) return list;

        Map<String, BaseInfoOption> boMap = list.stream().collect(Collectors.toMap(BaseInfoOption::getCode, bo -> bo));
        List<BaseInfoOption> treeFormatList = new LinkedList<>();
        for (BaseInfoOption baseInfoOption : boMap.values()) {
            if (baseInfoOption.getParentCode() == null) treeFormatList.add(baseInfoOption);
            else if (boMap.containsKey(baseInfoOption.getParentCode())) {
                String parentCode = baseInfoOption.getParentCode();
                if (boMap.get(parentCode).getChildren() == null) boMap.get(parentCode).setChildren(new LinkedList<>());
                boMap.get(parentCode).getChildren().add(baseInfoOption);
            }
        }

        return treeFormatList;
    }

    @GetMapping(value = "/vars/{baseInfoCode}/{parentCode}")
    public List<BaseInfoOption> getBaseInfoDetailsByParent(@PathVariable String baseInfoCode, @PathVariable String parentCode, Sort sort) {
        BaseInfo baseInfo = baseInfoService.getBaseInfoByCode(baseInfoCode);
        if (baseInfo == null) return Collections.emptyList();
        FilterEntity specification = FilterEntity.and(
                FilterEntity.equal("deleted", false),
                FilterEntity.equal("baseInfo", baseInfo)
        );
        BaseInfo parent = baseInfo.getParent();
        BaseInfoDetail parentDetail = baseInfoService.getBaseInfoDetailByBaseInfoCodeAndCode(parent.getCode(), parentCode);
        if (parentDetail != null)
            specification.add(FilterEntity.equal("parent", parentDetail));
        return ((List<BaseInfoDetail>) baseInfoDetailDao.findAll(specification.getSpecification(), sort == null ? Sort.unsorted() : sort))
                .stream().map(o -> BaseInfoOptionMapper.INSTANCE.convert(o)).collect(Collectors.toList());
    }

    @GetMapping(value = "var/{baseInfoCode}/{code}")
    public ResponseEntity getBaseInfoDetail(@PathVariable String baseInfoCode, @PathVariable(required = false) String code) {
        BaseInfoOption temp = BaseInfoOptionMapper.INSTANCE.convert(baseInfoService.getBaseInfoDetailByBaseInfoCodeAndCode(baseInfoCode, code));
        return ResponseEntity.ok(temp == null ? new BaseInfoOption().setCode(code) : temp);
    }

    @GetMapping(value = "get-date")
    public ObjectNode currentDate(@RequestParam(required = false, defaultValue = "fa") String locale, @RequestParam(required = false, defaultValue = "yyyy-MM-dd HH:mm:ss") String format) {
        ULocale uLocale = new ULocale(locale);
        SimpleDateFormat dateFormat = new SimpleDateFormat(format, uLocale);
        dateFormat.setNumberFormat(NumberFormat.getInstance());
        return new ObjectNode(JsonNodeFactory.instance).put("date", dateFormat.format(new Date()));
    }

    public enum VarsMode {
        LIST,
        TREE
    }
}
