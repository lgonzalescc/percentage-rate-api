package com.spring.challenge.responses;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CalculationResponse {
    private double num1;
    private double num2;
    private double rate;
    private double result;
}
