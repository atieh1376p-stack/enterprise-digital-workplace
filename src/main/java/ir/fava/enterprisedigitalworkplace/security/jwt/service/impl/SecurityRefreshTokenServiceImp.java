package ir.fava.enterprisedigitalworkplace.security.jwt.service.impl;

import ir.fava.enterprisedigitalworkplace.security.jwt.dao.SecurityRefreshTokenDao;
import ir.fava.enterprisedigitalworkplace.security.jwt.model.SecurityRefreshToken;
import ir.fava.enterprisedigitalworkplace.security.jwt.service.facade.SecurityRefreshTokenService;
import ir.fava.enterprisedigitalworkplace.security.jwt.util.JwtTokenUtil;
import ir.fava.enterprisedigitalworkplace.util.DateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Date;
import java.util.UUID;

@Service
public class SecurityRefreshTokenServiceImp implements SecurityRefreshTokenService {

    private final SecurityRefreshTokenDao securityRefreshTokenDao;

    @Autowired
    public SecurityRefreshTokenServiceImp(SecurityRefreshTokenDao securityRefreshTokenDao) {
        this.securityRefreshTokenDao = securityRefreshTokenDao;
    }

    public static void main(String[] args) {
        System.out.println(DateUtil.getPersianDateString(Date.from(Instant.now().plusSeconds(JwtTokenUtil.JWT_TOKEN_VALIDITY))));
    }

    @Override
    public SecurityRefreshToken createRefreshToken(String userId) {
        return securityRefreshTokenDao.save(new SecurityRefreshToken()
                .setRefreshToken(UUID.randomUUID().toString())
                .setExpiryDate(Date.from(Instant.now().plusSeconds(JwtTokenUtil.JWT_TOKEN_VALIDITY)))
                .setUserId(userId));
    }

    @Override
    public SecurityRefreshToken verifyExpiration(SecurityRefreshToken token) throws Exception {
        if (token.getExpiryDate().before(new Date())) {
            securityRefreshTokenDao.delete(token);
            throw new Exception("Refresh token was expired. Please make a new signin request");
        }
        return token;
    }
}
