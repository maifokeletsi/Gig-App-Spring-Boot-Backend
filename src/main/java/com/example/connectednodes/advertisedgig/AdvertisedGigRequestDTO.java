package com.example.connectednodes.advertisedgig;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdvertisedGigRequestDTO {
    private String payoutModel;
    private Double fullPayout;
    private String typeOfGig;
    private String description;
    private Boolean isOpen;
    private String block;
    private Double longitude;
    private Double latitude;
    private Long userId;
}
