package com.example.demosieuthi.controller;

import com.example.demosieuthi.entity.Khachhang;
import com.example.demosieuthi.service.KhachhangService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/khachhang")
public class KhachhangController {
    private final KhachhangService khachhangService;
    public KhachhangController(
            KhachhangService khachhangService
    ){
        this.khachhangService = khachhangService;
    }
    @GetMapping
    public List<Khachhang> getAll(){
        return khachhangService.getAll();
    }
    @PostMapping
    public Khachhang save(@Valid @RequestBody Khachhang khachhang){
        return khachhangService.save(khachhang);
    }
    @GetMapping("/{makh}")
    public Khachhang getById(@PathVariable  String makh){
        return khachhangService.getById(makh);
    }
    @PutMapping("/{makh}")
    public Khachhang update(@PathVariable  String makh,@Valid @RequestBody Khachhang khachhang){
        return khachhangService.update(makh, khachhang);
    }
    @DeleteMapping("/{makh}")
    public String delete( @PathVariable String makh){
        return  khachhangService.delete(makh);
    }
}