package com.astro.app.service;

import com.astro.app.dto.BirthDetailsRequest;
import com.astro.app.dto.HoroscopeResponse;
import com.astro.app.entity.BirthDetails;
import com.astro.app.entity.HoroscopeHistory;
import com.astro.app.entity.User;
import com.astro.app.repository.BirthDetailsRepository;
import com.astro.app.repository.HoroscopeHistoryRepository;
import com.astro.app.repository.UserRepository;
import com.astro.app.util.AstrologyUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AstrologyService {

    private final BirthDetailsRepository birthDetailsRepository;
    private final HoroscopeHistoryRepository horoscopeHistoryRepository;
    private final UserRepository userRepository;
    private final AstrologyUtil astrologyUtil;
    private final AIService aiService;

    public BirthDetails saveBirthDetails(String email, BirthDetailsRequest request) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        BirthDetails details = birthDetailsRepository.findByUserId(user.getId())
                .orElse(new BirthDetails());

        details.setUser(user);
        details.setDob(request.getDob());
        details.setBirthTime(request.getBirthTime());
        details.setBirthPlace(request.getBirthPlace());
        details.setZodiacSign(astrologyUtil.getZodiacSign(request.getDob()));
        details.setNumerologyNumber(astrologyUtil.getNumerologyNumber(request.getDob()));

        return birthDetailsRepository.save(details);
    }

    public HoroscopeResponse getTodayHoroscope(String email, String category) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        BirthDetails details = birthDetailsRepository.findByUserId(user.getId())
                .orElseThrow(() -> new IllegalArgumentException("Please add birth details first"));

        LocalDate today = LocalDate.now();

        return horoscopeHistoryRepository.findByUserIdAndReadingDateAndCategory(user.getId(), today, category)
                .map(h -> new HoroscopeResponse(details.getZodiacSign(), details.getNumerologyNumber(),
                        today, h.getCategory(), h.getAiPrediction()))
                .orElseGet(() -> generateAndSave(user, details, today, category));
    }

    private HoroscopeResponse generateAndSave(User user, BirthDetails details, LocalDate today, String category) {
        String prediction = aiService.generateHoroscope(
                details.getZodiacSign(), details.getNumerologyNumber(), category);

        HoroscopeHistory history = new HoroscopeHistory();
        history.setUser(user);
        history.setReadingDate(today);
        history.setCategory(category);
        history.setAiPrediction(prediction);

        horoscopeHistoryRepository.save(history);

        return new HoroscopeResponse(details.getZodiacSign(), details.getNumerologyNumber(),
                today, category, prediction);
    }

    public List<HoroscopeHistory> getHistory(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return horoscopeHistoryRepository.findByUserIdOrderByReadingDateDesc(user.getId());
    }
}