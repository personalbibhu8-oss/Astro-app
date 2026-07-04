package com.astro.app.controller;

import com.astro.app.dto.BirthDetailsRequest;
import com.astro.app.entity.BirthDetails;
import com.astro.app.entity.HoroscopeHistory;
import com.astro.app.service.AstrologyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/horoscope")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", allowedHeaders = "*") // Browser calls (CORS) allow karne ke liye
public class HoroscopeController {

    private final AstrologyService astrologyService;

    @PostMapping("/birth-details")
    public ResponseEntity<?> saveBirthDetails(Authentication auth, @RequestBody BirthDetailsRequest request) {
        String email = auth.getName();
        try {
            BirthDetails saved = astrologyService.saveBirthDetails(email, request);
            return ResponseEntity.ok(saved);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/today")
    public ResponseEntity<?> getTodayHoroscope(Authentication auth,
                                               @RequestParam(defaultValue = "general") String category) {
        String email = auth.getName();
        try {
            return ResponseEntity.ok(astrologyService.getTodayHoroscope(email, category));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/history")
    public ResponseEntity<List<HoroscopeHistory>> getHistory(Authentication auth) {
        String email = auth.getName();
        return ResponseEntity.ok(astrologyService.getHistory(email));
    }
}