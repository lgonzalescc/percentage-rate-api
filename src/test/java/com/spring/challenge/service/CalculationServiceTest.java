package com.spring.challenge.service;

import com.spring.challenge.responses.CalculationResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CalculationServiceTest {

    @Test
    void testCalculate() {

        ExternalRateProvider provider = mock(ExternalRateProvider.class);
        HistoryService history = mock(HistoryService.class);

        // El porcentaje mockeado
        when(provider.getRateOrFallback()).thenReturn(10.0);

        CalculationService service = new CalculationService(provider, history);

        CalculationResponse res = service.calculate(10.0, 20.0);

        assertEquals(10, res.getNum1());
        assertEquals(20, res.getNum2());
        assertEquals(10.0, res.getRate());
        assertEquals(33.0, res.getResult());

        // Verifica que se haya registrado history en forma async
        verify(history, times(1)).logAsync(eq("/api/v1/calculate"), any(), any());
    }
}
