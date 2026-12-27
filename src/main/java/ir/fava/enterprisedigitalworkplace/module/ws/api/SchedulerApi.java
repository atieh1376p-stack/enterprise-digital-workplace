//package ir.fava.enterprisedigitalworkplace.module.ws.api;
//
//
//import io.swagger.v3.oas.annotations.security.SecurityRequirement;
//import ir.fava.enterprisedigitalworkplace.EnterpriseDigitalWorkplaceApplication;
//import ir.fava.enterprisedigitalworkplace.module.common.ApiResponse;
//import ir.fava.enterprisedigitalworkplace.module.ws.dto.UpdateGoods;
//import ir.fava.enterprisedigitalworkplace.module.ws.service.DataUpdateService;
//import lombok.Synchronized;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.transaction.annotation.Transactional;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping(value = EnterpriseDigitalWorkplaceApplication.API_PREFIX + "scheduler/")
//@SecurityRequirement(name = EnterpriseDigitalWorkplaceApplication.SWAGGER_SECURITY_SCHEMA_NAME)
//public class SchedulerApi {
//
//    @Autowired
//    private DataUpdateService dataUpdateService;
//
//    @PostMapping(value = "${ws.data-services.goods.push-path}")
//    @Synchronized
//    @Transactional
//    public ApiResponse updateProductionGoodsBySchedulerPush(@RequestBody UpdateGoods request) {
////        return dataUpdateService.updateGoods(request);
//        return null;
//    }
//}
