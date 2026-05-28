package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.ChitietdonhangRequest;

import com.example.demosieuthi.entity.Chitietdonhang;

import com.example.demosieuthi.service.ChitietdonhangService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public List<Chitietdonhang> getAll(){

        return chitietdonhangService.getAll();
    }

    @PostMapping
    public Chitietdonhang save(

            @Valid
            @RequestBody
            ChitietdonhangRequest request

    ){

        return chitietdonhangService.save(
                request
        );
    }

    @GetMapping("/{id}")
    public Chitietdonhang getById(

            @PathVariable Long id

    ){

        return chitietdonhangService.getById(
                id
        );
    }

    @PutMapping("/{id}")
    public Chitietdonhang update(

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
    public String delete(

            @PathVariable Long id

    ){

        return chitietdonhangService.delete(
                id
        );
    }
}