package com.example.demosieuthi.controller;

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
    public Nhanvien save(@Valid @RequestBody Nhanvien nhanvien){
        return nhanvienService.save(nhanvien);
    }

    @GetMapping("/{manv}")
    public Nhanvien getById(@PathVariable String manv){
        return nhanvienService.getById(manv);
    }

    @PutMapping("/{manv}")
    public Nhanvien update(@PathVariable String manv,@Valid @RequestBody Nhanvien nhanvien){
        return nhanvienService.update(manv, nhanvien);
    }

    @DeleteMapping("/{manv}")
    public String delete(@PathVariable  String manv){
        return nhanvienService.delete(manv);
    }
}