package com.astro.app.util;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.Month;

@Component
public class AstrologyUtil {

    /**
     * Determines zodiac sign based on date of birth (day + month).
     */
    public String getZodiacSign(LocalDate dob) {
        int day = dob.getDayOfMonth();
        Month month = dob.getMonth();

        return switch (month) {
            case JANUARY -> day <= 19 ? "Capricorn" : "Aquarius";
            case FEBRUARY -> day <= 18 ? "Aquarius" : "Pisces";
            case MARCH -> day <= 20 ? "Pisces" : "Aries";
            case APRIL -> day <= 19 ? "Aries" : "Taurus";
            case MAY -> day <= 20 ? "Taurus" : "Gemini";
            case JUNE -> day <= 20 ? "Gemini" : "Cancer";
            case JULY -> day <= 22 ? "Cancer" : "Leo";
            case AUGUST -> day <= 22 ? "Leo" : "Virgo";
            case SEPTEMBER -> day <= 22 ? "Virgo" : "Libra";
            case OCTOBER -> day <= 22 ? "Libra" : "Scorpio";
            case NOVEMBER -> day <= 21 ? "Scorpio" : "Sagittarius";
            case DECEMBER -> day <= 21 ? "Sagittarius" : "Capricorn";
        };
    }

    /**
     * Calculates numerology "life path" number by reducing DOB digits to a single digit
     * (with 11, 22, 33 kept as master numbers).
     */
    public int getNumerologyNumber(LocalDate dob) {
        String dateStr = dob.toString().replace("-", ""); // yyyyMMdd
        int sum = 0;
        for (char c : dateStr.toCharArray()) {
            sum += Character.getNumericValue(c);
        }
        return reduceToSingleDigit(sum);
    }

    private int reduceToSingleDigit(int number) {
        while (number > 9 && number != 11 && number != 22 && number != 33) {
            int sum = 0;
            while (number > 0) {
                sum += number % 10;
                number /= 10;
            }
            number = sum;
        }
        return number;
    }
}
