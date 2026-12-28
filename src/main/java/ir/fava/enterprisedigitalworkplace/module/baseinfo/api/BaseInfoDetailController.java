package ir.fava.enterprisedigitalworkplace.module.baseinfo.api;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.fava.enterprisedigitalworkplace.EnterpriseDigitalWorkplaceApplication;
import ir.fava.enterprisedigitalworkplace.doc.ApiPageable;
import ir.fava.enterprisedigitalworkplace.jpa.FilterEntity;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.dao.BaseInfoDao;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.dao.BaseInfoDetailDao;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.model.BaseInfo;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.model.BaseInfoDetail;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = EnterpriseDigitalWorkplaceApplication.API_PREFIX + "base-info-detail/")
@SecurityRequirement(name = EnterpriseDigitalWorkplaceApplication.SWAGGER_SECURITY_SCHEMA_NAME)
public class BaseInfoDetailController {

    @Autowired
    private BaseInfoDetailDao baseInfoDetailDao;

    @Autowired
    private BaseInfoDao baseInfoDao;

    @Autowired
    private CacheManager baseInfoCacheManager;

    @Autowired
    private EntityManager entityManager;

    @GetMapping(value = "{baseInfoCode}/list")
    @ApiPageable
    public ObjectNode getDetails(@RequestParam(required = false) String query, @Parameter(hidden = true) Pageable pageable, @PathVariable String baseInfoCode) {
        FilterEntity filter = null;
        if (query != null && !query.isEmpty()) {
            filter = FilterEntity.or(FilterEntity.contains("b.code", query), FilterEntity.contains("b.title", query));
        }
        BaseInfo baseInfo = baseInfoDao.getByCodeAndDeleted(baseInfoCode, false);
        if (baseInfo == null) return null;

        BaseInfo temp = baseInfo;
        List<BaseInfo> parents = new LinkedList<>();
        while (temp.getParent() != null) {
            parents.add(temp.getParent());
            if (temp.getParent().getId() == temp.getId()) break;
            temp = temp.getParent();
        }

        String countQueryStr = "select count(*) ";
        String selectQueryStr = "select b.id,b.base_info_id,b.code,b.title,b.parent_id ";
        int index = 0;
        for (BaseInfo parent : parents) {
            selectQueryStr += String.format(", p%d.title as '%s_title', p%d.code as '%s_code'", index, parent.getCode(), index, parent.getCode());
            if (query != null && !query.isEmpty()) {
                filter.add(FilterEntity.contains(String.format("p%d.title", index), query));
                filter.add(FilterEntity.contains(String.format("p%d.code", index), query));
            }
            index++;
        }
        String fromQueryStr = " from base_info_detail b";
        index = 0;
        for (BaseInfo parent : parents) {
            fromQueryStr += String.format(" left join base_info_detail p%d on p%d.id = %s.parent_id", index, index, (index == 0 ? "b" : "p" + (index - 1)));
            index++;
        }
        String whereQueryStr = " where b.base_info_id=:BaseInfoId and b.deleted=0 ";
        if (filter != null) {
            whereQueryStr += " and (";
            for (int i = 0; i < filter.getRules().size(); i++) {
                FilterEntity filterEntity = filter.getRules().get(i);
                if (i > 0) whereQueryStr += " or ";
                whereQueryStr += String.format(" %s %s %s ", filterEntity.getFieldName(), filterEntity.getOperator().equals("CONTAINS") ? "like" : "=",
                        ":" + filterEntity.getFieldName().replace(".", "_"));
            }
            whereQueryStr += " )";
        }
        String orderByQueryStr = String.format(" order by %s ", pageable.getSort().isUnsorted() ? " b.created_date " :
                pageable.getSort().get().findFirst().get().getProperty() + " " + pageable.getSort().get().findFirst().get().getDirection().name());
        if (pageable.isPaged()) {
            orderByQueryStr += String.format(" OFFSET %d ROWS FETCH NEXT %d ROWS ONLY", pageable.getOffset(), pageable.getPageSize());
        }

//        System.out.println(countQueryStr + fromQueryStr + whereQueryStr);
//        System.out.println(selectQueryStr + fromQueryStr + whereQueryStr + orderByQueryStr);
        Query countQuery = entityManager.createNativeQuery(countQueryStr + fromQueryStr + whereQueryStr);
        Query selectQuery = entityManager.createNativeQuery(selectQueryStr + fromQueryStr + whereQueryStr + orderByQueryStr);
        countQuery.setParameter("BaseInfoId", baseInfo.getId());
        selectQuery.setParameter("BaseInfoId", baseInfo.getId());
        if (filter != null)
            for (FilterEntity filterEntity : filter.getRules()) {
                countQuery.setParameter(filterEntity.getFieldName().replace(".", "_"), filterEntity.getOperator().equals("CONTAINS") ? "%" + filterEntity.getValue() + "%" : filterEntity.getValue());
                selectQuery.setParameter(filterEntity.getFieldName().replace(".", "_"), filterEntity.getOperator().equals("CONTAINS") ? "%" + filterEntity.getValue() + "%" : filterEntity.getValue());
            }

        int total = ((Number) countQuery.getSingleResult()).intValue();
        List<Object[]> items = selectQuery.getResultList();
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode root = new ObjectNode(JsonNodeFactory.instance);
        root.put("size", pageable.isPaged() ? pageable.getPageSize() : total);
        root.put("totalElements", total);
        root.put("totalPages", total / (pageable.isPaged() ? pageable.getPageSize() : total));
        ArrayNode contentNode = root.putArray("content");
        for (Object[] entity : items) {
            ObjectNode row = new ObjectNode(JsonNodeFactory.instance);
            index = 0;
            row.put("id", (int) entity[index++]);
            row.put("baseInfoId", (int) entity[index++]);
            row.put("code", String.valueOf(entity[index++]));
            row.put("title", String.valueOf(entity[index++]));
            row.put("parentId", String.valueOf(entity[index++]));
            for (BaseInfo parent : parents) {
                Object object = entity[index++];
                row.put(parent.getCode() + "_title", object == null ? "" : String.valueOf(object));
                object = entity[index++];
                row.put(parent.getCode() + "_code", object == null ? "" : String.valueOf(object));
            }
            contentNode.add(row);
        }
        return root;
    }

    @PostMapping(value = "save")
    @CacheEvict(cacheManager = "baseInfoCacheManager", value = "cache.base.info.detail", allEntries = true)
    public BaseInfoDetail saveBaseInfoDetail(@RequestParam String title,
                                             @RequestParam(required = false) String enTitle,
                                             @RequestParam String code,
                                             @RequestParam(required = false) String value,
                                             @RequestParam String baseInfoCode,
                                             @RequestParam(required = false) String parentCode) throws Exception {

        BaseInfo baseInfo = baseInfoDao.getByCodeAndDeleted(baseInfoCode, false);

        BaseInfoDetail entity = (BaseInfoDetail) baseInfoDetailDao.findOne(FilterEntity.and(
                FilterEntity.equal("baseInfo", baseInfo),
                FilterEntity.equal("code", code)
        ).getSpecification()).orElse(new BaseInfoDetail().setCode(code).setBaseInfo(baseInfo));

        entity.setTitle(title).setEnTitle(enTitle).setValue(value);
        entity.setDeleted(false);
        if (parentCode != null) {
            Optional<BaseInfoDetail> parent = baseInfoDetailDao.findOne(FilterEntity.and(
                    FilterEntity.equal("baseInfo", baseInfo.getParent()),
                    FilterEntity.equal("code", parentCode)
            ).getSpecification());
            entity.setParent(parent.orElse(null));
        } else entity.setParent(null);

        baseInfoDetailDao.save(entity);
        return entity;
    }

    @PostMapping(value = "delete")
    @CacheEvict(cacheManager = "baseInfoCacheManager", value = "cache.base.info.detail", allEntries = true)
    public boolean delete(@RequestParam String baseInfoCode, @RequestParam String code) throws Exception {
        BaseInfo baseInfo = baseInfoDao.getByCodeAndDeleted(baseInfoCode, false);
        Optional<BaseInfoDetail> detail = baseInfoDetailDao.findOne(FilterEntity.and(
                FilterEntity.equal("baseInfo", baseInfo),
                FilterEntity.equal("code", code)
        ).getSpecification());
        if (!detail.isPresent()) return false;

        detail.get().setDeleted(true);
        baseInfoDetailDao.save(detail.get());
        return true;
    }

//    @PostMapping(value = "upload-excel", consumes = "multipart/form-data")
//    @CacheEvict(cacheManager = "baseInfoCacheManager", value = "cache.base.info.detail", allEntries = true)
//    public BaseInfoDetailUploadExcelResponse uploadExcel(@RequestParam("file") MultipartFile file, @RequestParam String baseInfoCode) throws IOException {
//        BaseInfo baseInfo = baseInfoDao.getByCodeAndDeleted(baseInfoCode, false);
//
//        BaseInfo baseInfoParent = baseInfo.getParent();
//        XSSFWorkbook wb = null;
//        List<BaseInfoDetail> baseInfoDetails = new LinkedList<>();
//        wb = new XSSFWorkbook(file.getInputStream());
//        XSSFSheet sheet = wb.getSheet(wb.getSheetName(0));
//        boolean failed = false;
//
//        CellStyle errorStyle = wb.createCellStyle();
//        errorStyle.setFillForegroundColor(IndexedColors.RED.getIndex());
//        errorStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
//        Font font = wb.createFont();
//        font.setColor(IndexedColors.BLACK.getIndex());
//        errorStyle.setFont(font);
//        errorStyle.setAlignment(HorizontalAlignment.CENTER);
//        errorStyle.setVerticalAlignment(VerticalAlignment.CENTER);
//
//        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
//            XSSFRow row = sheet.getRow(i);
//            try {
//                List<String> errorMessages = new LinkedList<>();
//                for (int j = 0; j <= 3; j++) {
//                    if (row.getCell(j) == null) row.createCell(j);
//                    row.getCell(j).setCellType(CellType.STRING);
//                }
//                String code = row.getCell(0).getStringCellValue();
//                if (StringUtils.isEmpty(code)) errorMessages.add("مقدار کد وارد نشده است");
//
//                String title = row.getCell(1).getStringCellValue();
//                if (StringUtils.isEmpty(title)) errorMessages.add("مقدار عنوان وارد نشده است");
//
//                String parentCode = row.getCell(2) == null ? null : row.getCell(2).getStringCellValue();
//
//                BaseInfoDetail baseInfoDetail = baseInfoDetailDao.getByBaseInfoAndCodeAndDeleted(baseInfo, code, false);
//                BaseInfoDetail baseInfoDetailParent = StringUtils.isEmpty(parentCode) ? null : baseInfoDetailDao.getByBaseInfoAndCodeAndDeleted(baseInfoParent, parentCode, false);
//
//                if (baseInfoParent != null && !StringUtils.isEmpty(parentCode) && baseInfoDetailParent == null)
//                    errorMessages.add("مقدار والد معتبر نیست");
//
//                if (baseInfoDetail == null) baseInfoDetail = new BaseInfoDetail().setBaseInfo(baseInfo);
//                baseInfoDetail.setCode(code).setTitle(title).setParent(baseInfoDetailParent).setDeleted(false);
//
//                baseInfoDetails.add(baseInfoDetail);
//
//                if (!errorMessages.isEmpty())
//                    throw new Exception(errorMessages.stream().collect(Collectors.joining(", ")));
//
//            } catch (Throwable e) {
//                row.createCell(3).setCellValue(e.getMessage());
//                for (int j = 0; j <= 3; j++) {
//                    row.getCell(j).setCellStyle(errorStyle);
//                }
//                failed = true;
//            }
//        }
//
//        BaseInfoDetailUploadExcelResponse response = new BaseInfoDetailUploadExcelResponse();
//
//        if (!failed) {
//            baseInfoDetailDao.saveAll(baseInfoDetails);
//            baseInfoCacheManager.getCache("cache.base.info.detail").clear();
//            response.setSuccess(true);
//        } else {
//            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
//            wb.write(outputStream);
//            response.setSuccess(true);
//            response.setResultDetail(new String(Base64.getEncoder().encode(outputStream.toByteArray()), StandardCharsets.UTF_8));
//        }
//        return response;
//    }

    @Data
    public static class BaseInfoDetailUploadExcelResponse {

        private boolean success;

        /**
         * result excel encoded by base64
         */
        private String resultDetail;

    }

}
