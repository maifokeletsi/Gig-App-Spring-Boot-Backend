package com.example.connectednodes.advertisedgig;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AdvertisedGigRepository extends JpaRepository<AdvertisedGig, Long> {
    List<AdvertisedGig> findByUserId(Long serviceOffererId);
}
