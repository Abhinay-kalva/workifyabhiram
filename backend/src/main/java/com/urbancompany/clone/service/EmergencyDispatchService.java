package com.urbancompany.clone.service;

import com.urbancompany.clone.model.Booking;
import com.urbancompany.clone.model.BookingStatus;
import com.urbancompany.clone.model.HomeService;
import com.urbancompany.clone.model.ProviderProfile;
import com.urbancompany.clone.model.User;
import com.urbancompany.clone.repository.BookingRepository;
import com.urbancompany.clone.repository.HomeServiceRepository;
import com.urbancompany.clone.repository.ProviderProfileRepository;
import com.urbancompany.clone.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class EmergencyDispatchService {

    private static final Logger log = LoggerFactory.getLogger(EmergencyDispatchService.class);

    private final ProviderProfileRepository providerRepository;
    private final BookingRepository bookingRepository;
    private final HomeServiceRepository serviceRepository;
    private final UserRepository userRepository;

    public EmergencyDispatchService(ProviderProfileRepository providerRepository, BookingRepository bookingRepository, HomeServiceRepository serviceRepository, UserRepository userRepository) {
        this.providerRepository = providerRepository;
        this.bookingRepository = bookingRepository;
        this.serviceRepository = serviceRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Booking initiateEmergencyDispatch(Long customerId, Long serviceId, double lat, double lng, String address) {
        log.info("Initiating Emergency Dispatch for serviceId: {} at Coordinates: [{}, {}]", serviceId, lat, lng);
        
        User customer = userRepository.findById(customerId)
            .orElseThrow(() -> new RuntimeException("Customer not found"));
            
        HomeService service = serviceRepository.findById(serviceId)
            .orElseThrow(() -> new RuntimeException("Service not found"));

        if (!service.getCategory().isEmergencyEligible()) {
            throw new RuntimeException("This service is not eligible for emergency dispatch.");
        }

        BigDecimal emergencyPremium = service.getBasePrice().multiply(new BigDecimal("1.50"));
        
        Booking defaultBooking = new Booking(customer, service, BookingStatus.SEARCHING_PROVIDER, true, emergencyPremium, lat, lng, address);
        Booking savedBooking = bookingRepository.save(defaultBooking);

        List<ProviderProfile> nearestProviders = providerRepository
            .findNearestEmergencyProviders(lat, lng, 15.0);

        if (nearestProviders.isEmpty()) {
            log.warn("No available emergency providers found within 15km radius of the user.");
            savedBooking.setStatus(BookingStatus.CANCELLED);
            return bookingRepository.save(savedBooking);
        }

        ProviderProfile assignedProvider = nearestProviders.get(0);
        log.info("Assigned emergency booking to provider ID: {}, Distance approx 30 minutes away.", assignedProvider.getId());
        
        savedBooking.setProvider(assignedProvider);
        savedBooking.setStatus(BookingStatus.ACCEPTED); 
        return bookingRepository.save(savedBooking);
    }
}
