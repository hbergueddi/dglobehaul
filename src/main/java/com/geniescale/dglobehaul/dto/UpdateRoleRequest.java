package com.geniescale.dglobehaul.dto;

import java.util.List;

public record UpdateRoleRequest(
        Integer id,
        String label,
        List<PermissionItem> permissions
) {
    public record PermissionItem(
            Integer menuId,
            Integer actionId,
            boolean granted
    ) {}
}