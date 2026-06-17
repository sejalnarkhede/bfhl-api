package com.sejal.bfhlapi.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.sejal.bfhlapi.dto.RequestDto;
import com.sejal.bfhlapi.service.BfhlService;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Override
    public Map<String, Object> processData(RequestDto request, String requestId) {

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();

        double sum = 0;
        int alphabetCount = 0;
        int numberCount = 0;
        int specialCharacterCount = 0;

        Set<String> uniqueValues = new LinkedHashSet<>();

        if (request.getData() != null) {
            for (String item : request.getData()) {

                if (item == null || item.trim().isEmpty()) {
                    continue;
                }

                uniqueValues.add(item);
            }
        }

      int validInputCount = 0;

if (request.getData() != null) {
    for (String item : request.getData()) {
        if (item != null && !item.trim().isEmpty()) {
            validInputCount++;
        }
    }
}

boolean containsDuplicates =
        uniqueValues.size() < validInputCount;

        Double largestNumber = null;
        Double smallestNumber = null;

        long startTime = System.currentTimeMillis();

Map<String, Integer> alphabetFrequency =
        new HashMap<>();

List<Double> sortedNumbers =
        new ArrayList<>();

int vowelCount = 0;

String longestAlphabeticValue = "";

String shortestAlphabeticValue = null;

        for (String item : uniqueValues) {

            if (item.matches("-?\\d+(\\.\\d+)?")) {

                double num = Double.parseDouble(item);
                sortedNumbers.add(num);

                sum += num;
                numberCount++;

                if (largestNumber == null || num > largestNumber)
                    largestNumber = num;

                if (smallestNumber == null || num < smallestNumber)
                    smallestNumber = num;

                if (num % 2 == 0)
                    evenNumbers.add(item);
                else
                    oddNumbers.add(item);

            }

           else if (item.matches("[A-Za-z]+")) {

    String upper = item.toUpperCase();

    alphabets.add(upper);

    alphabetCount += upper.length();

    for(char c : upper.toCharArray()) {

        String ch = String.valueOf(c);

        alphabetFrequency.put(
                ch,
                alphabetFrequency.getOrDefault(ch,0)+1);

        if("AEIOU".indexOf(c) >= 0)
            vowelCount++;
    }

    if(shortestAlphabeticValue == null
            || upper.length() <
            shortestAlphabeticValue.length()) {

        shortestAlphabeticValue = upper;
    }

    if(upper.length() >
            longestAlphabeticValue.length()) {

        longestAlphabeticValue = upper;
    }
}

            else if (item.matches("[A-Za-z0-9]+")) {

                String letters =
                        item.replaceAll("[^A-Za-z]", "");

                String numbers =
                        item.replaceAll("[^0-9]", "");

                if (!letters.isEmpty()) {
                    alphabets.add(letters.toUpperCase());
                    alphabetCount += letters.length();
                }

                if (!numbers.isEmpty()) {

                    double num =
                            Double.parseDouble(numbers);

                    sum += num;
                    numberCount++;

                    if (largestNumber == null || num > largestNumber)
                        largestNumber = num;

                    if (smallestNumber == null || num < smallestNumber)
                        smallestNumber = num;
                }

            }

            else {

                specialCharacters.add(item);
                specialCharacterCount++;

            }
        }

        Collections.sort(sortedNumbers);

long processingTime =
        System.currentTimeMillis() - startTime;
        Map<String, Object> response = new LinkedHashMap<>();

        response.put("is_success", true);
        response.put("request_id", requestId);

        response.put("odd_numbers", oddNumbers);
        response.put("even_numbers", evenNumbers);
        response.put("alphabets", alphabets);
        response.put("special_characters", specialCharacters);

        response.put("sum", String.valueOf(sum));

        response.put("largest_number",
                largestNumber == null ? null :
                        String.valueOf(largestNumber));

        response.put("smallest_number",
                smallestNumber == null ? null :
                        String.valueOf(smallestNumber));

        response.put("alphabet_count", alphabetCount);
        response.put("number_count", numberCount);
        response.put("special_character_count",
                specialCharacterCount);

       response.put("contains_duplicates",
        containsDuplicates);

response.put("unique_element_count",
        uniqueValues.size());

response.put(
        "sorted_numbers",
        sortedNumbers);

response.put(
        "vowel_count",
        vowelCount);

response.put(
        "alphabet_frequency",
        alphabetFrequency);

response.put(
        "longest_alphabetic_value",
        longestAlphabeticValue);

response.put(
        "shortest_alphabetic_value",
        shortestAlphabeticValue);

response.put(
        "processing_time_ms",
        processingTime);

Map<String,Object> summary =
        new LinkedHashMap<>();

summary.put(
        "total_elements_received",
        request.getData().size());

summary.put(
        "valid_elements_processed",
        validInputCount);

summary.put(
        "invalid_elements_ignored",
        request.getData().size()
                - validInputCount);

response.put(
        "summary",
        summary);

return response;
    }
}