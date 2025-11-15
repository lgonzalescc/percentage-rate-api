package com.spring.challenge.controller;

import com.spring.challenge.config.GlobalExceptionHandler;
import com.spring.challenge.responses.CalculationResponse;
import com.spring.challenge.service.CalculationService;
import com.spring.challenge.service.HistoryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = CalculationController.class)
public class CalculationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CalculationService calculationService;

    @MockitoBean
    private HistoryService historyService;

    @MockitoBean
    private GlobalExceptionHandler globalExceptionHandler;

    @Test
    void testCalculateEndpoint() throws Exception{
        CalculationResponse mockResponse = new CalculationResponse(10, 20, 10.0, 33.0);
        when(calculationService.calculate(10.0, 20.0)).thenReturn(mockResponse);
        mockMvc.perform(get("/api/v1/calculate")
                .param("num1", "10.0")
                .param("num2", "20.0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.num1").value(10))
                .andExpect(jsonPath("$.num2").value(20))
                .andExpect(jsonPath("$.rate").value(10.0))
                .andExpect(jsonPath("$.result").value(33.0));
    }

}
