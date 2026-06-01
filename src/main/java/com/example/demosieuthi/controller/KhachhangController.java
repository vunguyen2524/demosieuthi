package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.KhachhangRequest;
import com.example.demosieuthi.dto.response.KhachhangResponse;
import com.example.demosieuthi.dto.response.PageResponse;
import com.example.demosieuthi.service.KhachhangService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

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
    public PageResponse<KhachhangResponse> getAll(

            @RequestParam(defaultValue = "0")
            Integer pageNumber,

            @RequestParam(defaultValue = "10")
            Integer pageSize

    ) {

        return khachhangService.getAll(
                pageNumber,
                pageSize
        );
    }

    @PostMapping
    public KhachhangResponse save(@Valid @RequestBody KhachhangRequest request){
        return khachhangService.save(request);
    }

    @GetMapping("/{makh}")
    public KhachhangResponse getById(@PathVariable  Integer makh){
        return khachhangService.getById(makh);
    }

    @PutMapping("/{makh}")
    public KhachhangResponse update(@PathVariable  Integer makh,@Valid @RequestBody KhachhangRequest request){
        return khachhangService.update(makh, request);
    }

    @DeleteMapping("/{makh}")
    public void delete( @PathVariable Integer makh){
          khachhangService.delete(makh);
    }
}