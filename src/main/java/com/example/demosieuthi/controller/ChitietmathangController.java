package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.ChitietmathangRequest;
import com.example.demosieuthi.dto.response.ChitietmathangResponse;
import com.example.demosieuthi.dto.response.PageResponse;
import com.example.demosieuthi.service.ChitietmathangService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/chitietmathang")

public class ChitietmathangController {

    private final ChitietmathangService chitietmathangService;
    public ChitietmathangController(
            ChitietmathangService chitietmathangService
    ){
        this.chitietmathangService = chitietmathangService;
    }
    @GetMapping
    public PageResponse<ChitietmathangResponse> getAll(

            @RequestParam(defaultValue = "0")
            Integer pageNumber,

            @RequestParam(defaultValue = "10")
            Integer pageSize

    ){

        return chitietmathangService.getAll(
                pageNumber,
                pageSize
        );
    }

    @PostMapping
    public ChitietmathangResponse save(@Valid @RequestBody ChitietmathangRequest request){
        return chitietmathangService.save(request);
    }

    @GetMapping("/{id}")
    public  ChitietmathangResponse getById(@PathVariable  Long id){
        return chitietmathangService.getById(id);
    }

    @PutMapping("/{id}")
    public  ChitietmathangResponse update(@PathVariable  Long id,@Valid @RequestBody ChitietmathangRequest request){
        return chitietmathangService.update(id,request);
    }

    @DeleteMapping("/{id}")
    public  void delete(@PathVariable  Long id){
         chitietmathangService.delete(id);
    }
}