package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.MathangRequest;
import com.example.demosieuthi.dto.response.MathangResponse;
import com.example.demosieuthi.dto.response.PageResponse;

import com.example.demosieuthi.service.MathangService;
import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/mathang")
public class MathangController {
    private final MathangService mathangService;

    @GetMapping
    public PageResponse<MathangResponse> getAll(

            @RequestParam(defaultValue = "0")
            Integer pageNumber,

            @RequestParam(defaultValue = "10")
            Integer pageSize

    ) {

        return mathangService.getAll(
                pageNumber,
                pageSize
        );
    }

    @PostMapping
    public ResponseEntity<MathangResponse> save(@Valid @RequestBody MathangRequest request) {
        MathangResponse response = mathangService.save(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{masmh}")
    public MathangResponse getById(@PathVariable Integer masmh) {
        return mathangService.getById(masmh);
    }

    @PutMapping("/{masmh}")
    public MathangResponse update(@PathVariable Integer masmh, @Valid @RequestBody MathangRequest request) {
        return mathangService.update(masmh, request);
    }

    @DeleteMapping("/{masmh}")
    public ResponseEntity<Void> delete(@PathVariable Integer masmh) {
        mathangService.delete(masmh);
        return ResponseEntity
                .noContent()
                .build();
    }
}