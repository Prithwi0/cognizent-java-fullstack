package com.cognizant.composite.controller;

import com.cognizant.composite.model.CompositeResponse;
import com.cognizant.composite.service.CompositeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customer")
public class CompositeController {

    private final CompositeService compositeService;

    public CompositeController(CompositeService compositeService) {
        this.compositeService = compositeService;
    }

    @GetMapping("/{id}")
    public CompositeResponse getCustomerDetails(@PathVariable Long id) {
        return compositeService.getCustomerDetails(id);
    }
}
