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
        return ResponseEntity.ok(Map.of(
                "message", "Hello endpoint says hi to " + name,
                "status", "success"
        ));
    }

    @GetMapping("/formal/{name}/{prefix}")
    public ResponseEntity<Map<String, String>> formalGreeting(@PathVariable String name,
                                                             @PathVariable String prefix) {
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
