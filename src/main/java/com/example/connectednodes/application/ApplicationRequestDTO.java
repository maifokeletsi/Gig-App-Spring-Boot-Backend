package com.example.connectednodes.application;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationRequestDTO {
    private Long userId;
    private Long advertisedGigId;
    private String status;
}
