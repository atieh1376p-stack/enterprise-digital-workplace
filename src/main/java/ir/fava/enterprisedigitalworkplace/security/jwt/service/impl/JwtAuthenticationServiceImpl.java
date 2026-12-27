package ir.fava.enterprisedigitalworkplace.security.jwt.service.impl;

import ir.fava.enterprisedigitalworkplace.jpa.FilterEntity;
import ir.fava.enterprisedigitalworkplace.module.common.ApiResponse;
import ir.fava.enterprisedigitalworkplace.module.user.dao.UserDao;
import ir.fava.enterprisedigitalworkplace.module.user.model.Users;
import ir.fava.enterprisedigitalworkplace.security.jwt.UserPrincipal;
import ir.fava.enterprisedigitalworkplace.security.jwt.dao.SecurityRefreshTokenDao;
import ir.fava.enterprisedigitalworkplace.security.jwt.model.JwtRequest;
import ir.fava.enterprisedigitalworkplace.security.jwt.model.SecurityRefreshToken;
import ir.fava.enterprisedigitalworkplace.security.jwt.model.TokenResponse;
import ir.fava.enterprisedigitalworkplace.security.jwt.service.facade.JwtAuthenticationService;
import ir.fava.enterprisedigitalworkplace.security.jwt.service.facade.SecurityRefreshTokenService;
import ir.fava.enterprisedigitalworkplace.security.jwt.util.JwtTokenUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
@Slf4j
public class JwtAuthenticationServiceImpl implements JwtAuthenticationService {

    @Autowired
    CaptchaService captchaService;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Autowired
    private JwtUserDetailsServiceImpl jwtInMemoryUserDetailsService;

    @Autowired
    private SecurityRefreshTokenService securityRefreshTokenService;

    @Autowired
    private SecurityRefreshTokenDao securityRefreshTokenDao;

    @Autowired
    private UserDao userDao;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public ApiResponse generateAuthenticationToken(JwtRequest request) throws Exception {

        if (request.getCaptcha() == null || request.getGuid() == null || captchaService.getCaptcha(request.getGuid()) == null || !captchaService.getCaptcha(request.getGuid()).getText().equals(request.getCaptcha()))
            return ApiResponse.error("متن تصویر اشتباه است.");

        Optional<Users> user = userDao.findOne(FilterEntity.and(
                FilterEntity.equal("username", request.getUsername()),
                FilterEntity.equal("enabled", true)
        ).getSpecification());
        if (!user.isPresent() || !passwordEncoder.matches(request.getPassword(), user.get().getPassword())) {
            return ApiResponse.error("نام کاربری یا رمز عبور اشتباه است");
        }

//        final UserPrincipal userPrincipal = jwtInMemoryUserDetailsService.loadUserByUsername(request.getUsername());
        final UserPrincipal userPrincipal = UserPrincipal.create(user.get());

        final String token = jwtTokenUtil.generateToken(userPrincipal);
        TokenResponse tokenResponse = new TokenResponse();
        SecurityRefreshToken refreshToken = securityRefreshTokenService.createRefreshToken(userPrincipal.getUser().getId());
        tokenResponse.setApiToken(token);
        tokenResponse.setRefreshToken(refreshToken.getRefreshToken());
        tokenResponse.setTokenExpirationTime(refreshToken.getExpiryDate());
        return ApiResponse.success(tokenResponse);
    }

    @Override
    public ApiResponse refreshToken(String token) throws Exception {

        Optional<SecurityRefreshToken> refreshTokenOptional = securityRefreshTokenDao.getByRefreshToken(token);

        if (refreshTokenOptional.isEmpty())
            return ApiResponse.error("کاربری یافت نشد");

        securityRefreshTokenService.verifyExpiration(refreshTokenOptional.get());

        String username = userDao.getById(refreshTokenOptional.get().getUserId()).getUsername();

        final UserPrincipal userPrincipal = jwtInMemoryUserDetailsService.loadUserByUsername(username);

        userPrincipal.setApiToken(jwtTokenUtil.generateToken(userPrincipal));
        TokenResponse tokenResponse = new TokenResponse();
        SecurityRefreshToken refreshToken = securityRefreshTokenService.createRefreshToken(userPrincipal.getUser().getId());
        tokenResponse.setApiToken(token);
        tokenResponse.setRefreshToken(refreshToken.getRefreshToken());
        tokenResponse.setTokenExpirationTime(refreshToken.getExpiryDate());
        return ApiResponse.success(tokenResponse);
    }

    @Override
    public ApiResponse verifyToken(String token) throws Exception {
        String username = jwtTokenUtil.getUsernameFromToken(token);
        final UserPrincipal userPrincipal = jwtInMemoryUserDetailsService.loadUserByUsername(username);
        return ApiResponse.success(userPrincipal.getUser());
    }

    @Scheduled(cron = "0 0 20 1/1 * ?")
    public void invalidateTokens() {
        securityRefreshTokenDao.deleteAll(securityRefreshTokenDao.findAll(
                FilterEntity.and(FilterEntity.lessThan("expiryDate", new Date())).getSpecification()
        ));
    }
}
