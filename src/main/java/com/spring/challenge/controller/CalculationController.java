package com.spring.challenge.controller;

import com.spring.challenge.responses.CalculationResponse;
import com.spring.challenge.service.CalculationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/calculate")
@RequiredArgsConstructor
public class CalculationController {

    private final CalculationService calculationService;

    @GetMapping
    public ResponseEntity<CalculationResponse> calculate(@RequestParam double num1, @RequestParam double num2){
        return ResponseEntity.ok(calculationService.calculate(num1,num2));
    }

}
