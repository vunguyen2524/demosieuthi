package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.ChitietdonhangRequest;

import com.example.demosieuthi.dto.response.ChitietdonhangResponse;
import com.example.demosieuthi.dto.response.PageResponse;


import com.example.demosieuthi.service.ChitietdonhangService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/chitietdonhang")

public class ChitietdonhangController {

    private final
    ChitietdonhangService
            chitietdonhangService;

    public ChitietdonhangController(
            ChitietdonhangService
                    chitietdonhangService
    ){

        this.chitietdonhangService =
                chitietdonhangService;
    }

    @GetMapping
    public PageResponse<ChitietdonhangResponse> getAll(

            @RequestParam(defaultValue = "0")
            Integer pageNumber,

            @RequestParam(defaultValue = "10")
            Integer pageSize

    ){

        return chitietdonhangService.getAll(
                pageNumber,
                pageSize
        );
    }

    @PostMapping
    public ChitietdonhangResponse save(

            @Valid
            @RequestBody
            ChitietdonhangRequest request

    ){

        return chitietdonhangService.save(
                request
        );
    }

    @GetMapping("/{id}")
    public ChitietdonhangResponse getById(

            @PathVariable Long id

    ){

        return chitietdonhangService.getById(
                id
        );
    }

    @PutMapping("/{id}")
    public ChitietdonhangResponse update(

            @PathVariable Long id,

            @Valid
            @RequestBody
            ChitietdonhangRequest request

    ){

        return chitietdonhangService.update(
                id,
                request
        );
    }

    @DeleteMapping("/{id}")
    public void delete(

            @PathVariable Long id

    ){

         chitietdonhangService.delete(
                id
        );
    }
}