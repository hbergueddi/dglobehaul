package com.geniescale.dglobehaul.dto;


import com.geniescale.dglobehaul.model.AuditableEntity;
import com.geniescale.dglobehaul.model.Permission;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.List;
import java.util.Set;


@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoleDTO extends AuditableEntity {
    private Integer id;
    private String label;
    public List<PermissionDTO> permissions;
}
