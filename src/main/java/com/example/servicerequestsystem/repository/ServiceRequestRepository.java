package com.example.servicerequestsystem.repository;

import com.example.servicerequestsystem.model.ServiceRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRequestRepository extends JpaRepository<ServiceRequest, Long> {
}
