package com.example.demo.controller;

import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class TimeControllerTest {

    @Test
    void timeReturnsCurrentTimeInIsoFormat() throws Exception {
        Clock fixedClock = Clock.fixed(Instant.parse("2026-06-04T12:34:56Z"), ZoneOffset.UTC);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new TimeController(fixedClock)).build();

        mockMvc.perform(get("/api/time"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.time").value("2026-06-04T12:34:56Z"));
    }

    @Test
    void timeReturnsValueWithSystemClock() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new TimeController()).build();

        mockMvc.perform(get("/api/time"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.time").exists());
    }

    @Test
    void timeFormatsUsingProvidedPattern() throws Exception {
        Clock fixedClock = Clock.fixed(Instant.parse("2026-06-04T12:34:56Z"), ZoneOffset.UTC);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new TimeController(fixedClock)).build();

        mockMvc.perform(get("/api/time").param("format", "yyyy-MM-dd"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.time").value("2026-06-04"));
    }

    @Test
    void timeFallsBackToIsoForBlankFormat() throws Exception {
        Clock fixedClock = Clock.fixed(Instant.parse("2026-06-04T12:34:56Z"), ZoneOffset.UTC);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new TimeController(fixedClock)).build();

        mockMvc.perform(get("/api/time").param("format", ""))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.time").value("2026-06-04T12:34:56Z"));
    }

    @Test
    void timeReturnsBadRequestForInvalidFormat() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new TimeController()).build();

        mockMvc.perform(get("/api/time").param("format", "invalid-pattern!"))
                .andExpect(status().isBadRequest());
    }
}
