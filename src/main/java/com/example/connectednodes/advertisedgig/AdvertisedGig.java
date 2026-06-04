package com.example.connectednodes.advertisedgig;
import com.example.connectednodes.gigimage.GigImage;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdvertisedGig {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String payoutModel;
    private Double fullPayout;
    private String typeOfGig;
    @Column(length = 2000)
    private String description;
    private Boolean isOpen;
    private String block;
    private Double longitude;
    private Double latitude;
    private Long userId;
    @OneToMany(mappedBy = "advertisedGig", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default  // important if using Lombok @Builder
    private List<GigImage> images = new ArrayList<>();


    // Getters and Setters
    public void addImage(GigImage image)
    { images.add(image); image.setAdvertisedGig(this); }
    public void removeImage(GigImage image) { images.remove(image); image.setAdvertisedGig(null); }
// Getters & Setters (Lombok recommended if you use it)
}