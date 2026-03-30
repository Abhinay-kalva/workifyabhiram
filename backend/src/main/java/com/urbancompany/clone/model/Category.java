package com.urbancompany.clone.model;
import jakarta.persistence.*;

@Entity
@Table(name = "categories")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    private String description;
    private String iconUrl;
    @Column(name = "is_emergency_eligible")
    private boolean isEmergencyEligible;
    
    public Category() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getIconUrl() { return iconUrl; }
    public void setIconUrl(String iconUrl) { this.iconUrl = iconUrl; }
    public boolean isEmergencyEligible() { return isEmergencyEligible; }
    public void setEmergencyEligible(boolean emergencyEligible) { this.isEmergencyEligible = emergencyEligible; }
}
