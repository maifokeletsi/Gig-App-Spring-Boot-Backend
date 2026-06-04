package com.example.connectednodes.gigimage;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GigImageRepository extends JpaRepository<GigImage, Long> {
    List<GigImage> findByAdvertisedGig_Id(Long advertisedGigId);
}
