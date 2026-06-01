
package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.NhanvienRequest;
import com.example.demosieuthi.dto.response.NhanvienResponse;
import com.example.demosieuthi.dto.response.PageResponse;
import com.example.demosieuthi.service.NhanvienService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/nhanvien")

@RequiredArgsConstructor

public class NhanvienController {

    private final NhanvienService nhanvienService;

    @GetMapping
    public PageResponse<NhanvienResponse> getAll(

            @RequestParam(defaultValue = "0")
            Integer pageNumber,

            @RequestParam(defaultValue = "10")
            Integer pageSize

    ) {

        return nhanvienService.getAll(
                pageNumber,
                pageSize
        );
    }

    @PostMapping
    public NhanvienResponse save(
            @Valid
            @RequestBody
            NhanvienRequest request
    ){

        return nhanvienService.save(
                request
        );
    }

    @GetMapping("/{manv}")
    public NhanvienResponse getById(
            @PathVariable Integer manv
    ){

        return nhanvienService.getById(
                manv
        );
    }

    @PutMapping("/{manv}")
    public NhanvienResponse update(
            @PathVariable Integer manv,

            @Valid
            @RequestBody
            NhanvienRequest request
    ){

        return nhanvienService.update(
                manv,
                request
        );
    }

    @DeleteMapping("/{manv}")
    public void delete(
            @PathVariable Integer manv
    ){

         nhanvienService.delete(
                manv
        );
    }
}

