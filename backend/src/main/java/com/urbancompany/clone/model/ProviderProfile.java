package com.urbancompany.clone.model;
import jakarta.persistence.*;

@Entity
@Table(name = "provider_profiles")
public class ProviderProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    private Double workingRadiusKm;
    @Column(name = "is_available_for_emergency", nullable = false)
    private boolean isAvailableForEmergency;
    private Double currentLat;
    private Double currentLatTemp; // Placeholder to avoid conflict
    private Double currentLng;
    private Double rating;
    
    public ProviderProfile() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Double getWorkingRadiusKm() { return workingRadiusKm; }
    public void setWorkingRadiusKm(Double workingRadiusKm) { this.workingRadiusKm = workingRadiusKm; }
    public boolean isAvailableForEmergency() { return isAvailableForEmergency; }
    public void setAvailableForEmergency(boolean availableForEmergency) { this.isAvailableForEmergency = availableForEmergency; }
    public Double getCurrentLat() { return currentLat; }
    public void setCurrentLat(Double currentLat) { this.currentLat = currentLat; }
    public Double getCurrentLng() { return currentLng; }
    public void setCurrentLng(Double currentLng) { this.currentLng = currentLng; }
    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }
}
