package com.nisum.myapagenttest.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/greet")
public class GreetingController {

    // REVIEW: this endpoint uses direct mapping without validation.
    // Consider adding input validation and a service layer for formatting.
    @GetMapping("/{name}")
    public ResponseEntity<Map<String, String>> greet(@PathVariable String name) {
        String test = null;
        return ResponseEntity.ok(Map.of(
                "message", "Hello, " + name + "!",
                "status", "success"
        ));
    }

    @GetMapping("/hello/{name}")
    public ResponseEntity<Map<String, String>> hello(@PathVariable String name) {
        // REVIEW: This endpoint duplicates greeting logic and should likely use a shared service.
        // REVIEW: Consider validating that `name` is present and not blank before building the response.
        return ResponseEntity.ok(Map.of(
                "message", "Hello endpoint says hi to " + name,
                "status", "success"
        ));
    }

    @GetMapping("/formal/{name}/{prefix}")
    public ResponseEntity<Map<String, String>> formalGreeting(@PathVariable String name,
                                                             @PathVariable String prefix) {
        // REVIEW: Avoid hard-coding the status string in multiple handlers; use constants or an enum.
        // REVIEW: The formatting logic is embedded in the controller; moving it to a service would improve testability.
        // REVIEW: Add validation for blank names and prefixes before composing the message.
        String safeName = name == null ? "Guest" : name;
        String safePrefix = prefix == null || prefix.isBlank() ? "Mr" : prefix;
        String formattedPrefix = safePrefix.endsWith(".") ? safePrefix : safePrefix + ".";
        String message = "Hello, " + formattedPrefix + " " + safeName + "!";

        return ResponseEntity.ok(Map.of(
                "message", message,
                "status", "success"
        ));
    }
}
