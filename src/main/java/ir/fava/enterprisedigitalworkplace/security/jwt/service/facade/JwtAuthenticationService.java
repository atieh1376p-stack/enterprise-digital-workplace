package ir.fava.enterprisedigitalworkplace.security.jwt.service.facade;
import ir.fava.enterprisedigitalworkplace.module.common.ApiResponse;
import ir.fava.enterprisedigitalworkplace.security.jwt.model.JwtRequest;
public interface JwtAuthenticationService {
    ApiResponse generateAuthenticationToken(JwtRequest request) throws Exception;
    ApiResponse refreshToken(String token) throws Exception;
    ApiResponse verifyToken(String token) throws Exception;
}