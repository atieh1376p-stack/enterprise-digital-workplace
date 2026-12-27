package ir.fava.enterprisedigitalworkplace.module.ws.service;

import com.fasterxml.jackson.databind.node.ObjectNode;
import ir.fava.enterprisedigitalworkplace.jpa.FilterEntity;
import ir.fava.enterprisedigitalworkplace.jpa.FilterEntitySpecification;
import ir.fava.enterprisedigitalworkplace.module.common.ApiResponse;
import ir.fava.enterprisedigitalworkplace.module.user.dao.UserDao;
import ir.fava.enterprisedigitalworkplace.module.user.model.Users;
import ir.fava.enterprisedigitalworkplace.module.ws.dto.GetUserResponse;
import ir.fava.enterprisedigitalworkplace.security.jwt.model.JwtRequest;
import ir.fava.enterprisedigitalworkplace.security.jwt.service.facade.JwtAuthenticationService;
import ir.fava.enterprisedigitalworkplace.util.JSONUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SSOJwtAuthenticationService implements JwtAuthenticationService {

    @Autowired
    ServiceUtil serviceUtil;

    @Autowired
    UserDao userDao;

    @Override
    public ApiResponse generateAuthenticationToken(JwtRequest request) {
        try {
            return ApiResponse.success(serviceUtil.login(request.getUsername(), request.getPassword(), request.getCaptcha(), request.getGuid()));
        } catch (Exception e) {
            try {
                e.printStackTrace();
                String message = e.getMessage().substring(e.getMessage().indexOf(":") + 1).trim();
                message = message.substring(1, message.length() - 1).trim();
                ObjectNode errorNode = JSONUtil.getJsonFromString(message);
                return ApiResponse.error(errorNode.get("Message").textValue());
            } catch (Exception ex) {
                ex.printStackTrace();
                return ApiResponse.error("نام کاربری یا رمزعبور اشتباه است");
            }
        }
    }

    @Override
    public ApiResponse refreshToken(String token) throws Exception {
        return ApiResponse.success(serviceUtil.refreshToken(token));
    }

    @Override
    public ApiResponse<Users> verifyToken(String token) throws Exception {
        GetUserResponse response = serviceUtil.getUser(token);
        if (response != null) {
            Optional<Users> user = userDao.findOne(new FilterEntitySpecification(
                    FilterEntity.equal("username", response.getUsername())
            ));
            if (user.isPresent()) return ApiResponse.success(user.get());
            Users users = new Users().setId(response.getGuId()).setFirstName(response.getFirstName())
                    .setLastName(response.getLastName()).setUsername(response.getUsername()).setNationalCode(response.getNationalCode());
            userDao.save(users);
            return ApiResponse.success(users);
        }
        return null;
    }
}
