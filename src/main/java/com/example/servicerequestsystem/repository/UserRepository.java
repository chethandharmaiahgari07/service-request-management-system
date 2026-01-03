package com.example.servicerequestsystem.repository;

import com.example.servicerequestsystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
