package ir.fava.enterprisedigitalworkplace.module.ws.api;


import ir.fava.enterprisedigitalworkplace.module.common.ApiResponse;
import ir.fava.enterprisedigitalworkplace.module.user.model.Users;
import ir.fava.enterprisedigitalworkplace.module.ws.WSProperties;
import ir.fava.enterprisedigitalworkplace.module.ws.service.ServiceUtil;
import ir.fava.enterprisedigitalworkplace.security.jwt.model.CaptchaResponse;
import ir.fava.enterprisedigitalworkplace.security.jwt.model.JwtRequest;
import ir.fava.enterprisedigitalworkplace.security.jwt.model.TokenRequest;
import ir.fava.enterprisedigitalworkplace.security.jwt.model.TokenResponse;
import ir.fava.enterprisedigitalworkplace.security.jwt.service.facade.JwtAuthenticationService;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
@Aspect
public class SSOJwtAPI {

    @Qualifier("SSOJwtAuthenticationService")
    @Autowired
    private JwtAuthenticationService jwtAuthenticationService;

    @Autowired
    private ServiceUtil serviceUtil;

    @Autowired
    private WSProperties properties;

    @Around(value = "execution(* ir.fava.enterprisedigitalworkplace.security.jwt.api.JwtAPI.generateAuthenticationToken(..))")
    public ApiResponse<TokenResponse> generateAuthenticationToken(ProceedingJoinPoint jp) throws Throwable {
        if (!properties.isSsoJwtEnabled()) return (ApiResponse<TokenResponse>) jp.proceed();
        JwtRequest request = (JwtRequest) jp.getArgs()[0];
        return jwtAuthenticationService.generateAuthenticationToken(request);
    }

    @Around(value = "execution(* ir.fava.enterprisedigitalworkplace.security.jwt.api.JwtAPI.refreshToken(..))")
    public ApiResponse<TokenResponse> refreshToken(ProceedingJoinPoint jp) throws Throwable {
        if (!properties.isSsoJwtEnabled()) return (ApiResponse<TokenResponse>) jp.proceed();
        TokenRequest request = (TokenRequest) jp.getArgs()[0];
        return jwtAuthenticationService.refreshToken(request.getApiToken());
    }

    @Around(value = "execution(* ir.fava.enterprisedigitalworkplace.security.jwt.api.JwtAPI.verifyToken(..))")
    public ApiResponse<Users> verifyToken(ProceedingJoinPoint jp) throws Throwable {
        if (!properties.isSsoJwtEnabled()) return (ApiResponse<Users>) jp.proceed();
        TokenRequest request = (TokenRequest) jp.getArgs()[0];
        return jwtAuthenticationService.verifyToken(request.getApiToken());
    }

    @Around(value = "execution(* ir.fava.enterprisedigitalworkplace.security.jwt.api.JwtAPI.getCaptcha(..))")
    public CaptchaResponse getCaptcha(ProceedingJoinPoint jp) throws Throwable {
        if (!properties.isSsoJwtEnabled()) return (CaptchaResponse) jp.proceed();
        return serviceUtil.getCaptcha();
    }
}
