package com.astro.app.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class BirthDetailsRequest {
    private LocalDate dob;
    private LocalTime birthTime;
    private String birthPlace;
}
