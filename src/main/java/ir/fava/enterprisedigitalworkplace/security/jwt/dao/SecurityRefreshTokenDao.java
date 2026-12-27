package ir.fava.enterprisedigitalworkplace.security.jwt.dao;

import ir.fava.enterprisedigitalworkplace.security.jwt.model.SecurityRefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface SecurityRefreshTokenDao extends JpaRepository<SecurityRefreshToken, Integer>, JpaSpecificationExecutor<SecurityRefreshToken> {

    Optional<SecurityRefreshToken> getByRefreshToken(String refreshToken);
}
