package com.espe_plus.web.controller;

import com.espe_plus.domain.service.EcoAIService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private final EcoAIService ecoAIService;

    public ProductController(EcoAIService ecoAIService) {
        this.ecoAIService = ecoAIService;
    }

    @GetMapping("/slogan")
    public String generateSlogan(@RequestParam String item) {
        return ecoAIService.generateSlogan(item);
    }
}