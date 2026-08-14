package com.its.userservice.repository;

import com.its.userservice.entity.User;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	Optional<User> findByStatus(String status);

	Optional<User> findByRole(String role);

	Optional<User> findByEmail(String email);

	boolean existsByEmail(String email);
}
