package com.geniescale.dglobehaul.security;

import com.geniescale.dglobehaul.model.Permission;
import com.geniescale.dglobehaul.model.Role;
import com.geniescale.dglobehaul.model.User;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Getter
@RequiredArgsConstructor
public class CustomUserDetails implements UserDetails {

    private final Integer id;
    private final String username;
    private final String password;
    private final boolean accountNonExpired;
    private final boolean accountNonLocked;
    private final boolean credentialsNonExpired;
    private final boolean enabled;
    private final Role role;
    private final List<Permission> permissions;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
       return permissions.stream()
                .map(p -> new SimpleGrantedAuthority(p
                        .getAction().getLabel() + "_" + p.getMenu().getLabel()))
                .collect(Collectors.toSet());

    }

    public static CustomUserDetails fromUser(User user) {
        return new CustomUserDetails(
                user.getId(),
                user.getUsername(),
                user.getPassword(),
                user.isAccountNonExpired(),
                user.isAccountNonLocked(),
                user.isCredentialsNonExpired(),
                user.isEnabled(),
                user.getRole(),
                user.getRole().getPermissions()
        );
    }
}

