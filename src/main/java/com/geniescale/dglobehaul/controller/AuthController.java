package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.LoginRequest;
import com.geniescale.dglobehaul.dto.LoginResponse;
import com.geniescale.dglobehaul.model.User;
import com.geniescale.dglobehaul.security.JwtUtils;

import com.geniescale.dglobehaul.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import com.geniescale.dglobehaul.model.Permission;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        User user = userService.IgnoreCaseByUsername(loginRequest.getUsername());
        String token = jwtUtils.generateJwt((UserDetails) authentication.getPrincipal());

        List<LoginResponse.PermissionInfo> permissions = user.getRole().getPermissions().stream()
                .collect(Collectors.groupingBy(
                        Permission::getMenu,
                        Collectors.mapping(permission -> permission.getAction().getLabel(), Collectors.toList())
                ))
                .entrySet().stream()
                .map(e -> new LoginResponse.PermissionInfo(
                        e.getKey().getLabel(),
                        e.getKey().getRoute(),
                        e.getValue()
                ))
                .collect(Collectors.toList());

        LoginResponse response = new LoginResponse(
                user.getUsername(),
                user.getFirstName(),
                user.getLastName(),
                user.getRole().getLabel(),
                permissions,
                token
        );

        return ResponseEntity.ok(response);
    }
}
