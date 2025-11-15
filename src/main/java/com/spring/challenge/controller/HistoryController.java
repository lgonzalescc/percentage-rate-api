package com.spring.challenge.controller;

import com.spring.challenge.dto.HistoryDto;
import com.spring.challenge.responses.PagedResponse;
import com.spring.challenge.service.HistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/history")
@RequiredArgsConstructor
public class HistoryController {

    private final HistoryService historyService;

    @GetMapping
    public ResponseEntity<PagedResponse<HistoryDto>> getHistory(Pageable pageable) {
        return ResponseEntity.ok(historyService.getHistory(pageable));
    }
}
