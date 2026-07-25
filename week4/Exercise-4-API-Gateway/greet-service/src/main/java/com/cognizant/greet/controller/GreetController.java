package com.cognizant.greet.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for the greet service.
 */
@RestController
public class GreetController {

    /**
     * Returns the greeting message for the exercise.
     */
    @GetMapping("/greet")
    public String greet() {
        return "Hello from Greet Service";
    }
}
