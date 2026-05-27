package com.example.demosieuthi.controller;

import jakarta.validation.Valid;
import com.example.demosieuthi.entity.Donhang;
import com.example.demosieuthi.service.DonhangService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/donhang")

public class DonhangController {
    private final DonhangService donhangService;
    public DonhangController(
            DonhangService donhangService
    ){
        this.donhangService = donhangService;
    }
    @GetMapping
    public List<Donhang> getAll(){
        return donhangService.getAll();
    }
    @PostMapping
    public Donhang save(@Valid @RequestBody Donhang donhang){
        return donhangService.save(donhang);
    }
    @GetMapping("/{sohieudh}")
    public Donhang getById(@PathVariable String sohieudh){
        return  donhangService.getById(sohieudh);
    }
    @PutMapping("/{sohieudh}")
    public Donhang update(@PathVariable  String sohieudh, @Valid @RequestBody Donhang donhang){
        return donhangService.update(sohieudh,donhang);
    }
    @DeleteMapping("/{sohieudh}")
    public String delete(@PathVariable String sohieudh){
        return donhangService.delete(sohieudh);
    }
}