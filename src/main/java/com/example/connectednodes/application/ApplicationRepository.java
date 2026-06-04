package com.example.connectednodes.application;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ApplicationRepository extends JpaRepository<Application, Integer> {

    List<Application> findByAdvertisedGigId(Long advertisedGigId);

    @Query(
            value = "SELECT ag.id, ag.block, ag.description, ag.full_payout, ag.is_open, " +
                    "ag.latitude, ag.longitude, ag.payout_model, ag.type_of_gig, ag.id AS advertised_gig_id, " +
                    "COUNT(a.id) AS application_count " +
                    "FROM application a " +
                    "JOIN advertised_gig ag ON a.advertised_gig_id = ag.id " +
                    "GROUP BY ag.id, ag.block, ag.description, ag.full_payout, ag.is_open, " +
                    "ag.latitude, ag.longitude, ag.payout_model, ag.type_of_gig, ag.id",
            nativeQuery = true)
    List<Object[]> findApplicationsGroupedByGig();
    Optional<Application> findByUserIdAndAdvertisedGigId(Long userId, Long advertisedGigId);

}
