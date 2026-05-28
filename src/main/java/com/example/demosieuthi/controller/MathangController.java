package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.MathangRequest;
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
    public Mathang save(@Valid @RequestBody MathangRequest request){
        return  mathangService.save(request);
    }
    @GetMapping("/{masmh}")
    public  Mathang getById(@PathVariable  Integer masmh){
        return mathangService.getById(masmh);
    }
    @PutMapping("/{masmh}")
    public Mathang update(@PathVariable Integer masmh,@Valid @RequestBody MathangRequest request){
        return mathangService.update(masmh, request);
    }
    @DeleteMapping("/{masmh}")
    public String delete(@PathVariable  Integer masmh){
        return mathangService.delete(masmh);
    }
}