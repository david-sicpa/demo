package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    public Map<String, String> time() {
        ZonedDateTime now = ZonedDateTime.now(clock);
        return Map.of("time", now.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME));
    }
}
