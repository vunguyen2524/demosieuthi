package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.MathangRequest;
import com.example.demosieuthi.dto.response.MathangResponse;
import com.example.demosieuthi.dto.response.PageResponse;

import com.example.demosieuthi.service.MathangService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/mathang")
public class MathangController {
    private final MathangService mathangService;
    public MathangController(
            MathangService mathangService
    ){
        this.mathangService = mathangService;
    }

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
    public MathangResponse save(@Valid @RequestBody MathangRequest request){
        return  mathangService.save(request);
    }

    @GetMapping("/{masmh}")
    public  MathangResponse getById(@PathVariable  Integer masmh){
        return mathangService.getById(masmh);
    }

    @PutMapping("/{masmh}")
    public MathangResponse update(@PathVariable Integer masmh,@Valid @RequestBody MathangRequest request){
        return mathangService.update(masmh, request);
    }

    @DeleteMapping("/{masmh}")
    public void delete(@PathVariable  Integer masmh){
         mathangService.delete(masmh);
    }
}