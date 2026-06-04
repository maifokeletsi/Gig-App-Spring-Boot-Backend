package com.example.connectednodes.application;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationResponseDTO {
    private Integer id;
    private Long userId;
    private Long advertisedGigId;
    private String status;
}
