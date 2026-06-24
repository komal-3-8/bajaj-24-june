package com.bfhl.service.impl;

import com.bfhl.dto.BfhlRequest;
import com.bfhl.dto.BfhlResponse;
import com.bfhl.service.BfhlService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of {@link BfhlService}.
 *
 * ─────────────────────────────────────────────────────────────────────────
 * TODO – Replace the three constants below with your own details before
 *        hosting the API.
 * ─────────────────────────────────────────────────────────────────────────
 */
@Service
public class BfhlServiceImpl implements BfhlService {

    // ── Personal details – CHANGE THESE ──────────────────────────────────
    private static final String FULL_NAME   = "john_doe";      // lowercase, underscored
    private static final String DOB         = "17091999";      // ddmmyyyy
    private static final String EMAIL       = "john@xyz.com";
    private static final String ROLL_NUMBER = "ABCD123";
    // ─────────────────────────────────────────────────────────────────────

    /** user_id is derived once and reused for every response. */
    private static final String USER_ID = FULL_NAME + "_" + DOB;

    @Override
    public BfhlResponse processData(BfhlRequest request) {

        List<String> data = request.getData();

        List<String> evenNumbers      = new ArrayList<>();
        List<String> oddNumbers       = new ArrayList<>();
        List<String> alphabets        = new ArrayList<>();
        List<String> specialChars     = new ArrayList<>();
        List<Character> allAlphaChars = new ArrayList<>();   // flat list of every alpha char
        long sum = 0;

        for (String token : data) {

            // ── Numeric token ────────────────────────────────────────────
            if (isNumeric(token)) {
                long num = Long.parseLong(token);
                sum += num;
                if (num % 2 == 0) {
                    evenNumbers.add(token);
                } else {
                    oddNumbers.add(token);
                }

            // ── Pure-alphabetic token ─────────────────────────────────────
            } else if (isPureAlpha(token)) {
                alphabets.add(token.toUpperCase());
                for (char c : token.toCharArray()) {
                    allAlphaChars.add(c);
                }

            // ── Special-character token  ──────────────────────────────────
            } else {
                specialChars.add(token);
            }
        }

        // ── Build concat_string ─────────────────────────────────────────
        // 1. Reverse the flat character list
        // 2. Apply alternating caps starting with UPPER
        StringBuilder concatBuilder = new StringBuilder();
        int size = allAlphaChars.size();
        for (int i = 0; i < size; i++) {
            char c = allAlphaChars.get(size - 1 - i);   // reversed index
            if (i % 2 == 0) {
                concatBuilder.append(Character.toUpperCase(c));
            } else {
                concatBuilder.append(Character.toLowerCase(c));
            }
        }

        return BfhlResponse.builder()
                .isSuccess(true)
                .userId(USER_ID)
                .email(EMAIL)
                .rollNumber(ROLL_NUMBER)
                .oddNumbers(oddNumbers)
                .evenNumbers(evenNumbers)
                .alphabets(alphabets)
                .specialCharacters(specialChars)
                .sum(String.valueOf(sum))
                .concatString(concatBuilder.toString())
                .build();
    }

    // ── Helpers ───────────────────────────────────────────────────────────

    /**
     * Returns {@code true} if the entire token represents an integer
     * (optionally prefixed with a '-' sign).
     */
    private boolean isNumeric(String token) {
        if (token == null || token.isEmpty()) return false;
        int start = token.charAt(0) == '-' ? 1 : 0;
        if (start == token.length()) return false;
        for (int i = start; i < token.length(); i++) {
            if (!Character.isDigit(token.charAt(i))) return false;
        }
        return true;
    }

    /**
     * Returns {@code true} if every character in the token is alphabetic.
     */
    private boolean isPureAlpha(String token) {
        if (token == null || token.isEmpty()) return false;
        for (char c : token.toCharArray()) {
            if (!Character.isLetter(c)) return false;
        }
        return true;
    }
}
