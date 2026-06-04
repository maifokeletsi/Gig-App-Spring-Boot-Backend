package com.example.connectednodes.gigimage;

import com.example.connectednodes.advertisedgig.AdvertisedGig;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor  // Required by JPA
@AllArgsConstructor // For convenience
@Builder            // To allow .builder() in service
public class GigImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    private String fileType;

    @Lob
    private byte[] data;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "advertised_gig_id") // explicit FK column
    private AdvertisedGig advertisedGig;
}
