package com.ra.btvnsession7.security;

import com.ra.btvnsession7.model.entity.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class UserPrincipal implements UserDetails {

    private User user; // Entity gốc
    private Collection<? extends GrantedAuthority> authorities; // Danh sách quyền

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities; // Trả về quyền của user
    }

    @Override
    public String getPassword() {
        return user.getPassword(); // Lấy mật khẩu từ entity
    }

    @Override
    public String getUsername() {
        return user.getUsername(); // Lấy username từ entity
    }

    // Các phương thức còn lại như isAccountNonExpired, isEnabled... sẽ được tự động sinh ra nhờ @Data
}

