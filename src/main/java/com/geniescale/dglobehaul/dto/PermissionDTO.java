package com.geniescale.dglobehaul.dto;

import com.geniescale.dglobehaul.model.Action;
import com.geniescale.dglobehaul.model.Menu;
import com.geniescale.dglobehaul.model.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;


@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PermissionDTO {
    private Integer id;
    private ActionDTO action;
    private MenuDTO menu;
    private RoleDTO role;
    private boolean granted;
}
