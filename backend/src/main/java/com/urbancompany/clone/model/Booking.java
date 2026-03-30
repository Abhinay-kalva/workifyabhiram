package com.urbancompany.clone.model;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private User customer;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "provider_id")
    private ProviderProfile provider; 
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "service_id", nullable = false)
    private HomeService service;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status;
    private LocalDateTime scheduledTime;
    @Column(nullable = false)
    private boolean isEmergency;
    private BigDecimal totalPrice;
    private String addressText;
    private Double addressLat;
    private Double addressLng;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
    
    public Booking() {}
    public Booking(User customer, HomeService service, BookingStatus status, boolean isEmergency, BigDecimal totalPrice, double addressLat, double addressLng, String addressText) {
        this.customer = customer; this.service = service; this.status = status; this.isEmergency = isEmergency; this.totalPrice = totalPrice; this.addressLat = addressLat; this.addressLng = addressLng; this.addressText = addressText;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getCustomer() { return customer; }
    public void setCustomer(User customer) { this.customer = customer; }
    public ProviderProfile getProvider() { return provider; }
    public void setProvider(ProviderProfile provider) { this.provider = provider; }
    public HomeService getService() { return service; }
    public void setService(HomeService service) { this.service = service; }
    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { this.status = status; }
    public LocalDateTime getScheduledTime() { return scheduledTime; }
    public void setScheduledTime(LocalDateTime scheduledTime) { this.scheduledTime = scheduledTime; }
    public boolean isEmergency() { return isEmergency; }
    public void setEmergency(boolean emergency) { this.isEmergency = emergency; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }
    public String getAddressText() { return addressText; }
    public void setAddressText(String addressText) { this.addressText = addressText; }
    public Double getAddressLat() { return addressLat; }
    public void setAddressLat(Double addressLat) { this.addressLat = addressLat; }
    public Double getAddressLng() { return addressLng; }
    public void setAddressLng(Double addressLng) { this.addressLng = addressLng; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
