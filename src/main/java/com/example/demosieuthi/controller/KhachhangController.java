package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.KhachhangRequest;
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
    public Khachhang save(@Valid @RequestBody KhachhangRequest request){
        return khachhangService.save(request);
    }
    @GetMapping("/{makh}")
    public Khachhang getById(@PathVariable  Integer makh){
        return khachhangService.getById(makh);
    }
    @PutMapping("/{makh}")
    public Khachhang update(@PathVariable  Integer makh,@Valid @RequestBody KhachhangRequest request){
        return khachhangService.update(makh, request);
    }
    @DeleteMapping("/{makh}")
    public String delete( @PathVariable Integer makh){
        return  khachhangService.delete(makh);
    }
}