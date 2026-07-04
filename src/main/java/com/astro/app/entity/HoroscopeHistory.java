package com.astro.app.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "horoscope_history")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HoroscopeHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private User user;

    @Column(name = "reading_date", nullable = false)
    private LocalDate readingDate;

    @Column(name = "category")
    private String category; // love, career, health, general

    @Lob
    @Column(name = "ai_prediction", columnDefinition = "TEXT")
    private String aiPrediction;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
