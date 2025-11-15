package com.spring.challenge.service;

import com.spring.challenge.config.ExternalPercentageProperties;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cache.CacheManager;
import org.springframework.cache.interceptor.SimpleKey;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.cache.Cache;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
public class ExternalRateServiceFallbackTest {

    @Autowired
    ExternalRateService service;

    @Autowired
    CacheManager cacheManager;

    @Autowired
    ExternalPercentageProperties props;

    @BeforeEach
    void setup() {
        // forzar fallo
        props.setFailureRate(1.0);
    }

    @Test
    void testFallbackUsesCacheWhenExternalFails() {
        Cache cache = cacheManager.getCache("percentage");
        assertNotNull(cache);

        // clave real usada por @Cacheable
        cache.put(SimpleKey.EMPTY, 10.0);

        Double value = service.fetchExternalRate();

        assertEquals(10.0, value);
    }
}
