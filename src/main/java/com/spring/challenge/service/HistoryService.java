package com.spring.challenge.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.spring.challenge.dto.HistoryDto;
import com.spring.challenge.mapper.HistoryMapper;
import com.spring.challenge.model.History;
import com.spring.challenge.repository.HistoryRepository;
import com.spring.challenge.responses.PagedResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
@EnableAsync
public class HistoryService {

    private final HistoryRepository repository;
    private final ObjectMapper mapper = new ObjectMapper();
    private final HistoryMapper historyMapper;

    @Async
    public void logAsync(String endpoint, Object params, Object response) {
        try {
            repository.save(History.builder()
                    .endpoint(endpoint)
                    .params(mapper.writeValueAsString(params))
                    .response(mapper.writeValueAsString(response))
                    .createdAt(LocalDateTime.now())
                    .build());
        } catch (Exception e) {
            log.error("Error saving history", e);
        }
    }

    @Async
    public void logErrorAsync(String endpoint, Object params, String error) {
        try {
            repository.save(History.builder()
                    .endpoint(endpoint)
                    .params(mapper.writeValueAsString(params))
                    .error(error)
                    .createdAt(LocalDateTime.now())
                    .build());
        } catch (Exception e) {
            log.error("Error saving error history", e);
        }
    }

    public PagedResponse<HistoryDto> getHistory(Pageable pageable) {

        int maxSize = 100;
        if (pageable.getPageSize() > maxSize) {
            pageable = PageRequest.of(pageable.getPageNumber(), maxSize, pageable.getSort());
        }

        Page<HistoryDto> page = repository.findAll(pageable).map(historyMapper::toDto);

        return new PagedResponse<>(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );
    }

}
