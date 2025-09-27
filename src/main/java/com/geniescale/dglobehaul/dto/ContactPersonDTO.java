package com.geniescale.dglobehaul.dto;


import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ContactPersonDTO {
    private String name;
    private String email;
    private String phone;

}
