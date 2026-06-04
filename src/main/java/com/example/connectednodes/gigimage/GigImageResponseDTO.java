package com.example.connectednodes.gigimage;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GigImageResponseDTO {
    private Long id;
    private String fileName;
    private String fileType;
    private byte[] data;
    private Long advertisedGigId;

    // Optional: if you want to embed image content in API response
    // private String base64Data;
}
