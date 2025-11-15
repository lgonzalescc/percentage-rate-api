package com.spring.challenge.controller;

import com.spring.challenge.dto.HistoryDto;
import com.spring.challenge.responses.PagedResponse;
import com.spring.challenge.service.HistoryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(HistoryController.class)
public class HistoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private HistoryService historyService;

    @Test
    void testGetPagedHistory() throws Exception {

        // --- Fake DTO ---
        HistoryDto dto = new HistoryDto();
        dto.setId(1L);
        dto.setEndpoint("/api/v1/calculate");

        // --- Fake response wrapper ---
        PagedResponse<HistoryDto> pagedResponse = new PagedResponse<>(
                List.of(dto),
                0,
                20,
                1,
                1
        );

        when(historyService.getHistory(any())).thenReturn(pagedResponse);

        mockMvc.perform(get("/api/v1/history"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value(1))
                .andExpect(jsonPath("$.content[0].endpoint").value("/api/v1/calculate"))
                .andExpect(jsonPath("$.page").value(0))
                .andExpect(jsonPath("$.size").value(20))
                .andExpect(jsonPath("$.totalElements").value(1))
                .andExpect(jsonPath("$.totalPages").value(1));
    }
}
