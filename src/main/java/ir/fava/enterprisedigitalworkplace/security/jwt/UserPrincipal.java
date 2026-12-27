package ir.fava.enterprisedigitalworkplace.security.jwt;

import com.fasterxml.jackson.annotation.JsonIgnore;
import ir.fava.enterprisedigitalworkplace.module.user.model.Users;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.io.Serializable;
import java.time.Instant;
import java.util.Collection;
import java.util.Collections;

@Getter
@Setter
public class UserPrincipal implements UserDetails, Serializable {

    @JsonIgnore
    private String id;

    private String name;

    private String username;

    private String apiToken;

    private Instant tokenExpirationTime;

    private String refreshToken;

    @JsonIgnore
    private String email;

    @JsonIgnore
    private String password;

    private Collection<? extends GrantedAuthority> authorities;

    private Users user;

    public UserPrincipal(String id, String name, String username, String password, Collection<? extends GrantedAuthority> authorities, Users user) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.password = password;
        this.authorities = authorities;
        this.user = user;
    }


    public static UserPrincipal create(Users user) {
//        List<GrantedAuthority> authorities = new ArrayList<GrantedAuthority>() {{
//            add(new SimpleGrantedAuthority(String.join(",", user.getUserTypeNames())));
//        }};

        return new UserPrincipal(
                user.getId(),
                user.getFirstName() + " " + user.getLastName(),
                user.getUsername(),
                user.getPassword(),
                Collections.EMPTY_LIST,
                user
        );
    }


    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
