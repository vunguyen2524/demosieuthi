package com.example.demosieuthi.controller;

import com.example.demosieuthi.entity.Chitietmathang;
import com.example.demosieuthi.service.ChitietmathangService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public List<Chitietmathang> getAll(){
        return chitietmathangService.getAll();
    }
    @PostMapping
    public Chitietmathang save(@Valid @RequestBody Chitietmathang chitietmathang){
        return chitietmathangService.save(chitietmathang);
    }
    @GetMapping("/{id}")
    public  Chitietmathang getById(@PathVariable  Long id){
        return chitietmathangService.getById(id);
    }
    @PutMapping("/{id}")
    public  Chitietmathang update(@PathVariable  Long id,@Valid @RequestBody Chitietmathang chitietmathang){
        return chitietmathangService.update(id,chitietmathang);
    }
    @DeleteMapping("/{id}")
    public  String delete(@PathVariable  Long id){
        return chitietmathangService.delete(id);
    }
}