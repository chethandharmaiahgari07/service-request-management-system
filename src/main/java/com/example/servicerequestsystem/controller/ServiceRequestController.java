package com.example.servicerequestsystem.controller;

import com.example.servicerequestsystem.model.ServiceRequest;
import com.example.servicerequestsystem.model.User;
import com.example.servicerequestsystem.repository.UserRepository;
import com.example.servicerequestsystem.service.ServiceRequestService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/requests")
public class ServiceRequestController {

    private final ServiceRequestService service;
    private final UserRepository userRepository;

    public ServiceRequestController(ServiceRequestService service, UserRepository userRepository) {
        this.service = service;
        this.userRepository = userRepository;
    }

    @PostMapping("/{userId}")
    public ServiceRequest createRequest(
            @PathVariable Long userId,
            @RequestBody ServiceRequest request) {

        User user = userRepository.findById(userId).orElseThrow();
        request.setUser(user);
        return service.create(request);
    }
}
