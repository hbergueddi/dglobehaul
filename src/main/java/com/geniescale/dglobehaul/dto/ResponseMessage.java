package com.geniescale.dglobehaul.dto;

import lombok.*;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResponseMessage {
    private int statusCode=200;
    private LocalDateTime timestamp;
    private String message;
}
