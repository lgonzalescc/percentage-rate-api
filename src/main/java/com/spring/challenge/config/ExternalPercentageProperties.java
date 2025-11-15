package com.spring.challenge.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "external.percentage")
public class ExternalPercentageProperties {
    private Double fixedValue;
    private Double failureRate;
}
