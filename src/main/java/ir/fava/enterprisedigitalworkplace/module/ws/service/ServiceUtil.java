package ir.fava.enterprisedigitalworkplace.module.ws.service;

import ir.fava.enterprisedigitalworkplace.module.ws.WSProperties;
import ir.fava.enterprisedigitalworkplace.module.ws.dto.*;
import ir.fava.enterprisedigitalworkplace.security.jwt.model.CaptchaResponse;
import ir.fava.enterprisedigitalworkplace.security.jwt.model.TokenResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ServiceUtil {

    @Autowired
    private WSProperties properties;

    private String serviceUrl;

    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String salt = BCrypt.gensalt();
        System.out.println(salt);
        System.out.println(BCrypt.hashpw("test", salt));
    }

    public TokenResponse login(String username, String password, String captcha, String guid) throws Exception {
        RestTemplate restTemplate = new RestTemplateBuilder().build();
        JwtResponse response = restTemplate.postForEntity(getServiceUrl() + properties.getLoginPath(),
                new LoginRequest().setUsername(username).setPassword(password).setCaptcha(captcha).setGuid(guid), JwtResponse.class).getBody();

        return new TokenResponse().setApiToken(response.getJwtToken());
    }

    public TokenResponse refreshToken(String jwtToken) {
        RestTemplate restTemplate = new RestTemplateBuilder().build();
        HttpEntity request = new HttpEntity(createHeader(jwtToken));
        JwtResponse response = restTemplate.exchange(getServiceUrl() + properties.getRefreshTokenPath(), HttpMethod.POST, request, JwtResponse.class).getBody();
        return new TokenResponse().setApiToken(response.getJwtToken()).setRefreshToken(response.getJwtToken());
    }

    public GetUserResponse getUser(String jwtToken) {
        RestTemplate restTemplate = new RestTemplateBuilder().build();
        HttpEntity request = new HttpEntity(createHeader(jwtToken));
        GetUserResponse response = restTemplate.exchange(getServiceUrl() + properties.getGetUserPath(), HttpMethod.POST, request, GetUserResponse.class).getBody();
        return response;
    }

    public TokenResponse registerUser(RegisterUserRequest request) {
        RestTemplate restTemplate = new RestTemplateBuilder().build();
        JwtResponse response = restTemplate.postForEntity(getServiceUrl() + "/auth/api/service/RegisterUser", request, JwtResponse.class).getBody();

        return new TokenResponse().setApiToken(response.getJwtToken()).setRefreshToken(response.getJwtToken());
    }

    public CaptchaResponse getCaptcha() {
        RestTemplate restTemplate = new RestTemplateBuilder().build();
        CaptchaResponse response = restTemplate.postForEntity(getServiceUrl() + "/api/service/getcaptcha", null, CaptchaResponse.class).getBody();
        return response;
    }

    public String getServiceUrl() {
        if (serviceUrl == null) serviceUrl = properties.getSsoServiceUrl();
        return serviceUrl;
    }

    public void setServiceUrl(String serviceUrl) {
        this.serviceUrl = serviceUrl;
    }

    public UpdateGoods getGoodsData() {
        RestTemplate restTemplate = new RestTemplateBuilder().build();
        return restTemplate.postForEntity(properties.getDataServices().getOrDefault("goods", new WSProperties.Service())
                .getGetUrl(), null, UpdateGoods.class).getBody();

    }

    public void checkTokenValidity(String jwtToken) {
        RestTemplate restTemplate = new RestTemplateBuilder().build();
        HttpEntity request = new HttpEntity(createHeader(jwtToken));
        Boolean response = restTemplate.postForEntity(getServiceUrl() + properties.getCheckTokenValidityPath(), new TokenValidityRequest().setToken(jwtToken), Boolean.class).getBody();
        System.out.println(response);
//        return response;
    }

    public HttpHeaders createHeader(String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.add("Authorization", "Bearer " + token);
        return headers;
    }
}
