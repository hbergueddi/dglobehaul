package com.geniescale.dglobehaul.dto;

import com.geniescale.dglobehaul.model.Client;
import com.geniescale.dglobehaul.model.Product;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ClientProductDTO {
    private Integer id;
    private ClientDTO client;
    private ProductDTO product;
    private boolean active;


}
