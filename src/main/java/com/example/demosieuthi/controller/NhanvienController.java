package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.NhanvienRequest;
import com.example.demosieuthi.entity.Nhanvien;
import com.example.demosieuthi.service.NhanvienService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/nhanvien")
public class NhanvienController {

    private final NhanvienService nhanvienService;
    public NhanvienController(
            NhanvienService nhanvienService
    ){
        this.nhanvienService = nhanvienService;
    }

    @GetMapping
    public List<Nhanvien> getAll(){
        return nhanvienService.getAll();
    }

    @PostMapping
    public Nhanvien save(@Valid @RequestBody NhanvienRequest request){
        return nhanvienService.save(request);
    }

    @GetMapping("/{manv}")
    public Nhanvien getById(@PathVariable Integer manv){
        return nhanvienService.getById(manv);
    }

    @PutMapping("/{manv}")
    public Nhanvien update(@PathVariable Integer manv,@Valid @RequestBody NhanvienRequest request){
        return nhanvienService.update(manv, request);
    }

    @DeleteMapping("/{manv}")
    public String delete(@PathVariable  Integer manv){
        return nhanvienService.delete(manv);
    }
}