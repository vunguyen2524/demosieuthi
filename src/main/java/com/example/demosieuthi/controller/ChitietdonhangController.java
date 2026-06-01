package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.ChitietdonhangRequest;

import com.example.demosieuthi.dto.response.ChitietdonhangResponse;
import com.example.demosieuthi.dto.response.PageResponse;


import com.example.demosieuthi.service.ChitietdonhangService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/chitietdonhang")

public class ChitietdonhangController {

    private final
    ChitietdonhangService
            chitietdonhangService;


    @GetMapping
    public ResponseEntity<
            PageResponse<ChitietdonhangResponse>> getAll(

            @RequestParam(defaultValue = "0")
            Integer pageNumber,

            @RequestParam(defaultValue = "10")
            Integer pageSize

    ) {

        return
                ResponseEntity.ok(
                        chitietdonhangService.getAll(
                                pageNumber,
                                pageSize
                        )
                );
    }

    @PostMapping
    public ResponseEntity<ChitietdonhangResponse> save(

            @Valid
            @RequestBody
            ChitietdonhangRequest request

    ) {
        ChitietdonhangResponse response = chitietdonhangService.save(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);

    }

    @GetMapping("/{id}")
    public ResponseEntity<ChitietdonhangResponse> getById(

            @PathVariable Long id

    ) {

        return
                ResponseEntity.ok(
                        chitietdonhangService.getById(
                                id
                        )
                );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChitietdonhangResponse> update(

            @PathVariable Long id,

            @Valid
            @RequestBody
            ChitietdonhangRequest request

    ) {

        return
                ResponseEntity.ok(
                        chitietdonhangService.update(
                                id,
                                request
                        )
                );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(

            @PathVariable Long id

    ) {

        chitietdonhangService.delete(id);
        return ResponseEntity
                .noContent()
                .build();
    }
}