package com.spring.challenge.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.spring.challenge.dto.HistoryDto;
import com.spring.challenge.mapper.HistoryMapper;
import com.spring.challenge.model.History;
import com.spring.challenge.repository.HistoryRepository;
import com.spring.challenge.responses.PagedResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HistoryServiceTest {

    @Mock
    private HistoryRepository repository;

    @Mock
    private HistoryMapper mapper;

    @InjectMocks
    private HistoryService service;

    @Test
    void testLogAsyncSavesHistoryCorrectly() {
        service.logAsync("/api/v1/calc",
                Map.of("num1", 10),
                Map.of("result", 99)
        );

        verify(repository, times(1)).save(any(History.class));
    }

    @Test
    void testLogAsyncHandlesException() {
        when(repository.save(any())).thenThrow(new RuntimeException("DB error"));

        assertDoesNotThrow(() ->
                service.logAsync("/api/v1/calc", Map.of(), Map.of())
        );

        verify(repository, times(1)).save(any());
    }

    @Test
    void testGetHistoryPagination() {

        // --- Fake entity ---
        History history = History.builder()
                .id(1L)
                .endpoint("/test")
                .params("{}")
                .response("{}")
                .error(null)
                .createdAt(LocalDateTime.now())
                .build();

        Page<History> page = new PageImpl<>(List.of(history));

        when(repository.findAll(any(Pageable.class))).thenReturn(page);

        // --- Fake DTO returned by mapper ---
        HistoryDto dto = new HistoryDto();
        dto.setId(1L);
        dto.setEndpoint("/test");

        when(mapper.toDto(history)).thenReturn(dto);

        Pageable pageable = PageRequest.of(0, 50);

        // --- Execution ---
        PagedResponse<HistoryDto> result = service.getHistory(pageable);

        // --- Assertions ---
        assertEquals(1, result.getTotalElements());
        assertEquals(1, result.getContent().size());
        assertEquals("/test", result.getContent().get(0).getEndpoint());

        assertEquals(0, result.getPage());
        assertEquals(1, result.getSize());
        assertEquals(1, result.getTotalPages());

        // --- Verify interactions ---
        verify(repository).findAll(any(Pageable.class));
        verify(mapper).toDto(history);
    }
}

