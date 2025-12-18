package com.steven.backend.user_management.repository;

import com.steven.backend.user_management.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}