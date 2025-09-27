package com.geniescale.dglobehaul.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record CreateRoleRequest(
        @NotBlank String label,
        @NotNull List<PermissionItem> permissions
) {
    public record PermissionItem(
            @NotNull Integer menuId,
            @NotNull Integer actionId,
            boolean granted
    ) {}
}
