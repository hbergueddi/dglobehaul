package com.geniescale.dglobehaul.dto;

import com.geniescale.dglobehaul.model.Permission;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MenuDTO {
    private Integer id;
    private String label;
    private String description;
    private String route;
    private String icon;
    private Integer orderIndex;
    private List<MenuDTO> children;
    private boolean active;
    private boolean visible;

}
