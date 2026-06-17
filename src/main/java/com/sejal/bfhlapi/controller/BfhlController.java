package com.sejal.bfhlapi.controller;

import com.sejal.bfhlapi.dto.RequestDto;
import com.sejal.bfhlapi.service.BfhlService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/bfhl")
public class BfhlController {

    private final BfhlService bfhlService;

    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }

    @PostMapping
    public ResponseEntity<Map<String,Object>> process(
            @Valid @RequestBody RequestDto request,
            @RequestHeader(value = "X-Request-Id", required = false)
            String requestId) {

        return ResponseEntity.ok(
                bfhlService.processData(request, requestId)
        );
    }
}