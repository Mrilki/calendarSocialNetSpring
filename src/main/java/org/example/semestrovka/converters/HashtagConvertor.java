package org.example.semestrovka.converters;

import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;


@Component
public class HashtagConvertor {

    public List<String> parseHashtags(String input) {
        if (input == null || input.isBlank()) return Collections.emptyList();

        return Arrays.stream(input.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(s -> s.startsWith("#") ? s.substring(1) : s)
                .distinct()
                .toList();
    }
}
