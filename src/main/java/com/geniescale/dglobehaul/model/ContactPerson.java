package com.geniescale.dglobehaul.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Embeddable
public class ContactPerson {

    @Column(name = "contact_name", length = 100)
    @Size(min=2,max = 100)
    @NotNull
    private String name;

    @Column(name = "contact_email", length = 100)
    @Email
    @Size(max = 100)

    private String email;

    @Column(name = "contact_phone", length = 20)
    @Size(min=7,max = 20)
    @NotNull
    private String phone;
}
