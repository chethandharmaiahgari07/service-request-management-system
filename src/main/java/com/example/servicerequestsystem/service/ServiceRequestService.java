package com.example.servicerequestsystem.service;

import com.example.servicerequestsystem.model.ServiceRequest;
import com.example.servicerequestsystem.repository.ServiceRequestRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ServiceRequestService {

    private final ServiceRequestRepository repository;

    public ServiceRequestService(ServiceRequestRepository repository) {
        this.repository = repository;
    }

    public ServiceRequest create(ServiceRequest request) {
        request.setStatus("OPEN");
        request.setCreatedAt(LocalDateTime.now());
        return repository.save(request);
    }
}
