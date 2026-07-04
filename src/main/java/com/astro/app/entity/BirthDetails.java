package com.astro.app.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "birth_details")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BirthDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;

    @Column(name = "dob", nullable = false)
    private LocalDate dob;

    @Column(name = "birth_time")
    private LocalTime birthTime;

    @Column(name = "birth_place")
    private String birthPlace;

    @Column(name = "zodiac_sign")
    private String zodiacSign;

    @Column(name = "numerology_number")
    private Integer numerologyNumber;
}
