package com.astro.app.repository;

import com.astro.app.entity.HoroscopeHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface HoroscopeHistoryRepository extends JpaRepository<HoroscopeHistory, Long> {
    List<HoroscopeHistory> findByUserIdOrderByReadingDateDesc(Long userId);
    Optional<HoroscopeHistory> findByUserIdAndReadingDateAndCategory(Long userId, LocalDate readingDate, String category);
}