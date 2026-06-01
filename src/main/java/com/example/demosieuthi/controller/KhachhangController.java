package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.KhachhangRequest;
import com.example.demosieuthi.dto.response.KhachhangResponse;
import com.example.demosieuthi.dto.response.PageResponse;
import com.example.demosieuthi.service.KhachhangService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/khachhang")
@RequiredArgsConstructor
public class KhachhangController {

    private final KhachhangService khachhangService;


    @GetMapping
    public ResponseEntity<
            PageResponse<KhachhangResponse>
            > getAll(


            @RequestParam(defaultValue = "0")
            Integer pageNumber,


            @RequestParam(defaultValue = "10")
            Integer pageSize


    ) {

        return ResponseEntity.ok(
                khachhangService.getAll(
                        pageNumber,
                        pageSize
                )
        );
    }

    @PostMapping
    public ResponseEntity<KhachhangResponse> save(@Valid @RequestBody KhachhangRequest request) {
        KhachhangResponse response = khachhangService.save(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{makh}")
    public ResponseEntity<KhachhangResponse> getById(@PathVariable Integer makh) {
        return
                ResponseEntity.ok(
                        khachhangService.getById(makh)
                );
    }

    @PutMapping("/{makh}")
    public ResponseEntity<KhachhangResponse>
    update(@PathVariable Integer makh,
           @Valid @RequestBody KhachhangRequest request) {
        return ResponseEntity.ok(
                khachhangService.update(makh, request)
        );
    }

    @DeleteMapping("/{makh}")
    public ResponseEntity<Void> delete(@PathVariable Integer makh) {

        khachhangService.delete(makh);
        return ResponseEntity
                .noContent()
                .build();
    }
}

