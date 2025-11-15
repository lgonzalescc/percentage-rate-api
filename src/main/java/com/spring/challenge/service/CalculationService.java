package com.spring.challenge.service;

import com.spring.challenge.responses.CalculationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class CalculationService {

    private final ExternalRateProvider rateProvider;
    private final HistoryService historyService;

    public CalculationResponse calculate(double num1, double num2){
        double sum = num1 + num2;
        Double rate = rateProvider.getRateOrFallback();
        double result = sum * (1 + rate / 100);

        CalculationResponse response = new CalculationResponse(num1, num2, rate, result);
        historyService.logAsync("/api/v1/calculate", Map.of("num1", num1, "num2", num2), response);
        return response;
    }
}
