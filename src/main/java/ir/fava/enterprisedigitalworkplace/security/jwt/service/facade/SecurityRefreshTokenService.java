package ir.fava.enterprisedigitalworkplace.security.jwt.service.facade;


import ir.fava.enterprisedigitalworkplace.security.jwt.model.SecurityRefreshToken;

public interface SecurityRefreshTokenService {
    SecurityRefreshToken createRefreshToken(String userId);

    SecurityRefreshToken verifyExpiration(SecurityRefreshToken token) throws Exception;
//    UUID deleteByUserId(UUID userId);
}
