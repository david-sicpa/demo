package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.time.Clock;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TimeController {

    private final Clock clock;

    public TimeController() {
        this(Clock.systemUTC());
    }

    TimeController(Clock clock) {
        this.clock = clock;
    }

    @GetMapping("/time")
    public Map<String, String> time(@RequestParam(required = false) String format) {
        ZonedDateTime now = ZonedDateTime.now(clock);
        DateTimeFormatter formatter = resolveFormatter(format);
        return Map.of("time", now.format(formatter));
    }

    private DateTimeFormatter resolveFormatter(String format) {
        if (format == null || format.isBlank()) {
            return DateTimeFormatter.ISO_OFFSET_DATE_TIME;
        }
        try {
            return DateTimeFormatter.ofPattern(format);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid time format pattern: " + format);
        }
    }
}
