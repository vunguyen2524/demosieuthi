package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.ChitietmathangRequest;
import com.example.demosieuthi.dto.response.ChitietmathangResponse;
import com.example.demosieuthi.dto.response.PageResponse;
import com.example.demosieuthi.service.ChitietmathangService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/chitietmathang")
@RequiredArgsConstructor
public class ChitietmathangController {

    private final ChitietmathangService chitietmathangService;

    @GetMapping
    public ResponseEntity<
            PageResponse<ChitietmathangResponse>
            > getAll(

            @RequestParam(defaultValue = "0")
            Integer pageNumber,

            @RequestParam(defaultValue = "10")
            Integer pageSize

    ) {

        return ResponseEntity.ok(chitietmathangService.getAll(
                        pageNumber,
                        pageSize
                )
        );
    }

    @PostMapping
    public ResponseEntity<ChitietmathangResponse> save(@Valid @RequestBody ChitietmathangRequest request) {
        ChitietmathangResponse response = chitietmathangService.save(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChitietmathangResponse>
    getById(@PathVariable Long id) {
        return
                ResponseEntity.ok(
                        chitietmathangService.getById(id)
                );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChitietmathangResponse>
    update(
            @PathVariable Long id,
            @Valid @RequestBody ChitietmathangRequest request
    ) {
        return ResponseEntity.ok(
                chitietmathangService.update(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        chitietmathangService.delete(id);
        return ResponseEntity
                .noContent()
                .build();
    }
}