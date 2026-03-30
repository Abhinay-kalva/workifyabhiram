package com.urbancompany.clone.repository;

import com.urbancompany.clone.model.ProviderProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProviderProfileRepository extends JpaRepository<ProviderProfile, Long> {
    
    // Simple lookup for any provider online.
    List<ProviderProfile> findByIsAvailableForEmergencyTrue();
    
    // Complex native spatial query using the Haversine formula to find providers
    // within a certain radius, ordered by closest first for the Emergency Dispatch.
    @Query(value = "SELECT * FROM provider_profiles p WHERE p.is_available_for_emergency = true AND " +
           "(6371 * acos(cos(radians(:latitude)) * cos(radians(p.current_lat)) * " +
           "cos(radians(p.current_lng) - radians(:longitude)) + " +
           "sin(radians(:latitude)) * sin(radians(p.current_lat)))) <= :radiusKm " +
           "ORDER BY (6371 * acos(cos(radians(:latitude)) * cos(radians(p.current_lat)) * " +
           "cos(radians(p.current_lng) - radians(:longitude)) + " +
           "sin(radians(:latitude)) * sin(radians(p.current_lat)))) ASC", nativeQuery = true)
    List<ProviderProfile> findNearestEmergencyProviders(
            @Param("latitude") double latitude, 
            @Param("longitude") double longitude, 
            @Param("radiusKm") double radiusKm);
}
