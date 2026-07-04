package com.astro.app.repository;

import com.astro.app.entity.BirthDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BirthDetailsRepository extends JpaRepository<BirthDetails, Long> {
    Optional<BirthDetails> findByUserId(Long userId);
}
