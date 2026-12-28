package ir.fava.enterprisedigitalworkplace.module.file.api;


import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.fava.enterprisedigitalworkplace.EnterpriseDigitalWorkplaceApplication;
import ir.fava.enterprisedigitalworkplace.module.file.dao.UploadFileDao;
import ir.fava.enterprisedigitalworkplace.module.file.model.UploadFile;
import ir.fava.enterprisedigitalworkplace.module.file.service.UploadFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;
import java.net.URLEncoder;
import java.util.Optional;

@RestController
@RequestMapping(value = EnterpriseDigitalWorkplaceApplication.API_PREFIX + "file/")
@SecurityRequirement(name = EnterpriseDigitalWorkplaceApplication.SWAGGER_SECURITY_SCHEMA_NAME)
public class FileApi {

    @Autowired
    UploadFileService uploadFileService;

    @Autowired
    UploadFileDao uploadFileDao;

    @GetMapping(value = "download/{id}")
    @ResponseBody
    @PreAuthorize("permitAll()")
    public void downloadFile(@PathVariable String id, HttpServletResponse response) throws Exception {

        id = id.indexOf(".") >= 0 ? id.substring(0, id.indexOf(".")) : id;
        Optional<UploadFile> fileModel = uploadFileDao.findById(id);
        if (!fileModel.isPresent() || fileModel.get().getDeleted() || fileModel.get().getContent() == null) return;
        response.setContentType(fileModel.get().getContentType());
        response.setHeader("Content-Disposition", "attachment; filename=\"" + URLEncoder.encode(fileModel.get().getOriginalFileName(), "UTF-8"));
        response.getOutputStream().write(fileModel.get().getContent());
        response.flushBuffer();
    }


}
