package com.geniescale.dglobehaul.dto;

import com.geniescale.dglobehaul.model.Trip;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TripDocumentDTO {
    private Integer id;
    private String description;
    private String value1;
    private String value2;
    private String url;
    private TripDTO trip;
    private TripDocFieldDTO TripDocField ;
    private TripDocCategoryDTO TripDocCategory ;

}
