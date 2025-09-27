package com.geniescale.dglobehaul.dto;

import java.util.List;

public record LoginResponse(
        String username,

        String lastName,

        String firstName,

        String role,
        List<PermissionInfo> permissions,
        String token
) {
    public record PermissionInfo(
            String menuName,
            String menuPath,
            List<String> actions
    ) {}
}