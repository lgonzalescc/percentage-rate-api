package com.spring.challenge.service;

import com.spring.challenge.config.ExternalPercentageProperties;
import com.spring.challenge.exception.ExternalServiceException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.interceptor.SimpleKey;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@Slf4j
@RequiredArgsConstructor
public class ExternalRateService {

    private final CacheManager cacheManager;
    private final ExternalPercentageProperties props;
    private final Random random = new Random();

    @Cacheable("percentage")
    public Double fetchExternalRate() {
        if (random.nextDouble() < props.getFailureRate()) {
            throw new ExternalServiceException("Simulated external failure");
        }
        return props.getFixedValue();
    }

    public Double getCachedRate() {
        Cache cache = cacheManager.getCache("percentage");
        if (cache == null) return null;

        Cache.ValueWrapper wrapper = cache.get(SimpleKey.EMPTY);
        if (wrapper == null) return null;

        return (Double) wrapper.get();
    }

}
