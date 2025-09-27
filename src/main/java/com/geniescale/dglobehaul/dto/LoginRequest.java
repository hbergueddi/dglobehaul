package com.geniescale.dglobehaul.dto;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequest {
	String username;
	String password;
}
