package com.urbancompany.clone.service;

import com.urbancompany.clone.model.Role;
import com.urbancompany.clone.model.User;
import com.urbancompany.clone.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User registerCustomer(String name, String email, String password, String phone) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email already taken");
        }
        
        User user = new User(name, email, password, phone, Role.CUSTOMER);
        return userRepository.save(user);
    }
}
