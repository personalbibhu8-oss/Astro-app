package com.astro.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HoroscopeResponse {
    private String zodiacSign;
    private Integer numerologyNumber;
    private LocalDate readingDate;
    private String category;
    private String prediction;
}
