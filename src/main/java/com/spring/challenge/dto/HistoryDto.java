package com.spring.challenge.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Map;

@Data
public class HistoryDto {

    private Long id;
    private String endpoint;
    private Map<String, Object> params;
    private Map<String, Object> response;
    private String error;

    private LocalDateTime createdAt;
}
