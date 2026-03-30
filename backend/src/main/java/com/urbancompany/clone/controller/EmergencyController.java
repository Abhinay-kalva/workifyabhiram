package com.urbancompany.clone.controller;

import com.urbancompany.clone.model.Booking;
import com.urbancompany.clone.service.EmergencyDispatchService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/emergency")
@CrossOrigin(origins = "*") // Allows React frontend to access APIs
public class EmergencyController {

    private final EmergencyDispatchService dispatchService;

    public EmergencyController(EmergencyDispatchService dispatchService) {
        this.dispatchService = dispatchService;
    }

    @PostMapping("/dispatch")
    public ResponseEntity<Booking> initiateDispatch(@RequestBody DispatchRequest request) {
        Booking booking = dispatchService.initiateEmergencyDispatch(
                request.getCustomerId(),
                request.getServiceId(),
                request.getLat(),
                request.getLng(),
                request.getAddress()
        );
        return ResponseEntity.ok(booking);
    }
}

class DispatchRequest {
    private Long customerId;
    private Long serviceId;
    private double lat;
    private double lng;
    private String address;

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public Long getServiceId() { return serviceId; }
    public void setServiceId(Long serviceId) { this.serviceId = serviceId; }
    public double getLat() { return lat; }
    public void setLat(double lat) { this.lat = lat; }
    public double getLng() { return lng; }
    public void setLng(double lng) { this.lng = lng; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
