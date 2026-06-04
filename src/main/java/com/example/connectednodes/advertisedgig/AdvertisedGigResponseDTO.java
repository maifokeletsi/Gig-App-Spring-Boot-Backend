package com.example.connectednodes.advertisedgig;

import com.example.connectednodes.gigimage.GigImageResponseDTO;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdvertisedGigResponseDTO {
    private Long id;
    private String payoutModel;
    private Double fullPayout;
    private String typeOfGig;
    private String description;
    private Boolean isOpen;
    private String block;
    private Double longitude;
    private Double latitude;
    private Long userId;
    private List<Long> imagesIds;
}
