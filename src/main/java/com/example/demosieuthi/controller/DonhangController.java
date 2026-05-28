package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.DonhangRequest;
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
    public Donhang save(@Valid @RequestBody DonhangRequest request){
        return donhangService.save(request);
    }
    @GetMapping("/{sohieudh}")
    public Donhang getById(@PathVariable Integer sohieudh){
        return  donhangService.getById(sohieudh);
    }
    @PutMapping("/{sohieudh}")
    public Donhang update(@PathVariable  Integer sohieudh, @Valid @RequestBody DonhangRequest request){
        return donhangService.update(sohieudh, request);
    }
    @DeleteMapping("/{sohieudh}")
    public String delete(@PathVariable Integer sohieudh){
        return donhangService.delete(sohieudh);
    }
}