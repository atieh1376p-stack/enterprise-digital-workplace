package ir.fava.enterprisedigitalworkplace.security.jwt.api;


import ir.fava.enterprisedigitalworkplace.EnterpriseDigitalWorkplaceApplication;
import ir.fava.enterprisedigitalworkplace.module.common.ApiResponse;
import ir.fava.enterprisedigitalworkplace.module.user.model.Users;
import ir.fava.enterprisedigitalworkplace.security.jwt.model.CaptchaResponse;
import ir.fava.enterprisedigitalworkplace.security.jwt.model.JwtRequest;
import ir.fava.enterprisedigitalworkplace.security.jwt.model.TokenRequest;
import ir.fava.enterprisedigitalworkplace.security.jwt.model.TokenResponse;
import ir.fava.enterprisedigitalworkplace.security.jwt.service.facade.JwtAuthenticationService;
import ir.fava.enterprisedigitalworkplace.security.jwt.service.impl.CaptchaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping(EnterpriseDigitalWorkplaceApplication.API_PREFIX + "auth/")
public class JwtAPI {

    @Qualifier("jwtAuthenticationServiceImpl")
    @Autowired
    private JwtAuthenticationService jwtAuthenticationService;

    @Autowired
    private CaptchaService captchaService;

    @PostMapping("authenticate")
    public ApiResponse<TokenResponse> generateAuthenticationToken(@RequestBody JwtRequest request) throws Exception {
        return jwtAuthenticationService.generateAuthenticationToken(request);
    }

    @GetMapping("is-connect")
    public boolean isConnect() {
        return true;
    }


    @PostMapping("refresh-token")
    public ApiResponse<TokenResponse> refreshToken(@RequestBody TokenRequest tokenRequest) throws Exception {
        return jwtAuthenticationService.refreshToken(tokenRequest.getApiToken());
    }

    @PostMapping("verify-token")
    public ApiResponse<Users> verifyToken(@RequestBody TokenRequest tokenRequest) throws Exception {
        return jwtAuthenticationService.verifyToken(tokenRequest.getApiToken());
    }

    @PostMapping("logout")
    public ApiResponse<Users> logout(@RequestBody TokenRequest tokenRequest) throws Exception {
        return jwtAuthenticationService.verifyToken(tokenRequest.getApiToken());
    }

    @GetMapping("get-captcha")
    public CaptchaResponse getCaptcha(HttpSession session) throws Exception {
        CaptchaResponse response = captchaService.newCaptcha();
        return response;
    }
}
