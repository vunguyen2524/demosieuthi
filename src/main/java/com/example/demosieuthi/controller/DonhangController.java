package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.DonhangRequest;
import com.example.demosieuthi.dto.response.DonhangResponse;
import com.example.demosieuthi.dto.response.PageResponse;
import jakarta.validation.Valid;
import com.example.demosieuthi.service.DonhangService;
import org.springframework.web.bind.annotation.*;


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
    public PageResponse<DonhangResponse> getAll(

            @RequestParam(defaultValue = "0")
            Integer pageNumber,

            @RequestParam(defaultValue = "10")
            Integer pageSize

    ){

        return donhangService.getAll(
                pageNumber,
                pageSize
        );
    }

    @PostMapping
    public DonhangResponse save(@Valid @RequestBody DonhangRequest request){
        return donhangService.save(request);
    }

    @GetMapping("/{sohieudh}")
    public DonhangResponse getById(@PathVariable Integer sohieudh){
        return  donhangService.getById(sohieudh);
    }

    @PutMapping("/{sohieudh}")
    public DonhangResponse update(@PathVariable  Integer sohieudh, @Valid @RequestBody DonhangRequest request){
        return donhangService.update(sohieudh, request);
    }

    @DeleteMapping("/{sohieudh}")
    public void delete(@PathVariable Integer sohieudh){
         donhangService.delete(sohieudh);
    }
}