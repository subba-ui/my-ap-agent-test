package com.nisum.myapagenttest.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(GreetingController.class)
class GreetingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void greet_returnsGreetingMessage() throws Exception {
        mockMvc.perform(get("/api/greet/World"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello, World!"))
                .andExpect(jsonPath("$.status").value("success"));
    }

    // REVIEW: add parameterized tests for other names and invalid inputs.
    @Test
    void hello_returnsHelloEndpointMessage() throws Exception {
        mockMvc.perform(get("/api/greet/hello/World"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello endpoint says hi to World"))
                .andExpect(jsonPath("$.status").value("success"));
    }

    @Test
    void formalGreeting_returnsFormattedMessage() throws Exception {
        mockMvc.perform(get("/api/greet/formal/World/Dr"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello, Dr. World!"))
                .andExpect(jsonPath("$.status").value("success"));
    }
}
