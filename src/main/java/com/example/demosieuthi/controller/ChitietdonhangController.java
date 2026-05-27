package com.example.demosieuthi.controller;

import com.example.demosieuthi.entity.Chitietdonhang;
import com.example.demosieuthi.service.ChitietdonhangService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chitietdonhang")

public class ChitietdonhangController {

    private final ChitietdonhangService chitietdonhangService;

    public ChitietdonhangController(
            ChitietdonhangService chitietdonhangService
    ) {
        this.chitietdonhangService = chitietdonhangService;
    }

    @GetMapping
    public List<Chitietdonhang> getAll() {

        return chitietdonhangService.getAll();
    }

    @PostMapping
    public Chitietdonhang save(

            @Valid
            @RequestBody
            Chitietdonhang chitietdonhang

    ) {

        return chitietdonhangService.save(
                chitietdonhang
        );
    }

    @GetMapping("/{id}")
    public Chitietdonhang getById(

            @PathVariable Long id

    ) {

        return chitietdonhangService.getById(id);
    }

    @PutMapping("/{id}")
    public Chitietdonhang update(

            @PathVariable Long id,

            @Valid
            @RequestBody
            Chitietdonhang chitietdonhang

    ) {

        return chitietdonhangService.update(
                id,
                chitietdonhang
        );
    }

    @DeleteMapping("/{id}")
    public String delete(

            @PathVariable Long id

    ) {

        return chitietdonhangService.delete(id);
    }
}