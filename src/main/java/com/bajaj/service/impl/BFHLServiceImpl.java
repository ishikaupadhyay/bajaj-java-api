package com.bajaj.service.impl;

import com.bajaj.dto.RequestDTO;
import com.bajaj.dto.ResponseDTO;
import com.bajaj.service.BFHLService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class BFHLServiceImpl implements BFHLService {

    private static final String USER_ID = "ishika_upadhyay_13082005";
    private static final String EMAIL = "ishikaupadhyay230142@acropolis.in";
    private static final String ROLL_NUMBER = "0827CD231039";

    @Override
    public ResponseDTO processData(RequestDTO requestDTO) {
        ResponseDTO response = new ResponseDTO();
        response.setUserId(USER_ID);
        response.setEmail(EMAIL);
        response.setRollNumber(ROLL_NUMBER);

        try {
            List<String> data = requestDTO.getData();

            List<String> oddNumbers = new ArrayList<>();
            List<String> evenNumbers = new ArrayList<>();
            List<String> alphabets = new ArrayList<>();
            List<String> specialCharacters = new ArrayList<>();
            long sum = 0;
            List<Character> allAlphabetChars = new ArrayList<>();

            for (String element : data) {
                if (isNumeric(element)) {
                    // It's a numeric string
                    long value = Long.parseLong(element);
                    sum += value;
                    if (value % 2 == 0) {
                        evenNumbers.add(element);
                    } else {
                        oddNumbers.add(element);
                    }
                    // Also extract alphabet chars from numeric strings (there are none, but for consistency)
                    for (char c : element.toCharArray()) {
                        if (Character.isLetter(c)) {
                            allAlphabetChars.add(c);
                        }
                    }
                } else if (isAlpha(element)) {
                    // Element contains only letters → add uppercased to alphabets list
                    alphabets.add(element.toUpperCase());
                    // Extract individual alphabet characters
                    for (char c : element.toCharArray()) {
                        allAlphabetChars.add(c);
                    }
                } else if (isAlphanumeric(element)) {
                    // Mixed alphanumeric — not purely alpha, not purely numeric
                    // Extract alphabet characters
                    for (char c : element.toCharArray()) {
                        if (Character.isLetter(c)) {
                            allAlphabetChars.add(c);
                        }
                    }
                } else {
                    // Non-alphanumeric → special characters
                    specialCharacters.add(element);
                }
            }

            // Build concat_string: reverse the full sequence, then alternating caps
            Collections.reverse(allAlphabetChars);
            StringBuilder concatBuilder = new StringBuilder();
            for (int i = 0; i < allAlphabetChars.size(); i++) {
                char c = allAlphabetChars.get(i);
                if (i % 2 == 0) {
                    concatBuilder.append(Character.toUpperCase(c));
                } else {
                    concatBuilder.append(Character.toLowerCase(c));
                }
            }

            response.setOddNumbers(oddNumbers);
            response.setEvenNumbers(evenNumbers);
            response.setAlphabets(alphabets);
            response.setSpecialCharacters(specialCharacters);
            response.setSum(String.valueOf(sum));
            response.setConcatString(concatBuilder.toString());
            response.setSuccess(true);

        } catch (Exception e) {
            response.setSuccess(false);
            response.setOddNumbers(Collections.emptyList());
            response.setEvenNumbers(Collections.emptyList());
            response.setAlphabets(Collections.emptyList());
            response.setSpecialCharacters(Collections.emptyList());
            response.setSum("0");
            response.setConcatString("");
        }

        return response;
    }

    private boolean isNumeric(String str) {
        if (str == null || str.isEmpty()) return false;
        try {
            Long.parseLong(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isAlpha(String str) {
        if (str == null || str.isEmpty()) return false;
        for (char c : str.toCharArray()) {
            if (!Character.isLetter(c)) return false;
        }
        return true;
    }

    private boolean isAlphanumeric(String str) {
        if (str == null || str.isEmpty()) return false;
        for (char c : str.toCharArray()) {
            if (!Character.isLetterOrDigit(c)) return false;
        }
        return true;
    }
}
