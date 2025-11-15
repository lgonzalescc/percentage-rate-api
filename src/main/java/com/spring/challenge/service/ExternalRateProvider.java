package com.spring.challenge.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ExternalRateProvider {

    private final ExternalRateService service;

    public Double getRateOrFallback() {

        //Intentar leer del cache primero
        Double cached = service.getCachedRate();
        if (cached != null) {
            return cached;
        }

        //Si no hay cache → llamar al servicio externo (puede fallar)
        return service.fetchExternalRate();
    }
}
