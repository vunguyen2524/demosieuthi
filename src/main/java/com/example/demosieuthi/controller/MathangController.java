package com.example.demosieuthi.controller;

import com.example.demosieuthi.entity.Mathang;
import com.example.demosieuthi.service.MathangService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public List<Mathang> getAll(){
        return mathangService.getAll();
    }
    @PostMapping
    public Mathang save(@Valid @RequestBody Mathang mathang){
        return  mathangService.save(mathang);
    }
    @GetMapping("/{masmh}")
    public  Mathang getById(@PathVariable  String masmh){
        return mathangService.getById(masmh);
    }
    @PutMapping("/{masmh}")
    public Mathang update(@PathVariable String masmh,@Valid @RequestBody Mathang mathang){
        return mathangService.update(masmh,mathang);
    }
    @DeleteMapping("/{masmh}")
    public String delete(@PathVariable  String masmh){
        return mathangService.delete(masmh);
    }
}