package com.spring.challenge.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@ExtendWith(SpringExtension.class)
class ExternalRateServiceTest {

    @Autowired
    private ExternalRateService service;

    @Test
    void testCacheWorks(){
        Double rate1 = service.fetchExternalRate();
        Double rate2 = service.fetchExternalRate();
        assertSame(rate1,rate2);
    }
}

