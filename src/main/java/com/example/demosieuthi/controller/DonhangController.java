package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.DonhangRequest;
import com.example.demosieuthi.dto.response.DonhangResponse;
import com.example.demosieuthi.dto.response.PageResponse;
import com.example.demosieuthi.service.DonhangService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/donhang")

public class DonhangController {
    private final DonhangService donhangService;


    @GetMapping
    public ResponseEntity<
            PageResponse<DonhangResponse>
            > getAll(

            @RequestParam(defaultValue = "0")
            Integer pageNumber,

            @RequestParam(defaultValue = "10")
            Integer pageSize

    ) {

        return ResponseEntity.ok(
                donhangService.getAll(
                        pageNumber,
                        pageSize
                )
        );
    }

    @PostMapping
    public ResponseEntity<DonhangResponse> save(@Valid @RequestBody DonhangRequest request) {

        DonhangResponse response = donhangService.save(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{sohieudh}")
    public ResponseEntity<
            DonhangResponse
            > getById(@PathVariable Integer sohieudh) {

        return
                ResponseEntity.ok(
                        donhangService.getById(sohieudh
                        )
                );
    }

    @PutMapping("/{sohieudh}")
    public ResponseEntity<DonhangResponse>
    update(
            @PathVariable Integer sohieudh,
            @Valid @RequestBody DonhangRequest request
    ) {
        return ResponseEntity.ok(
                donhangService.update(sohieudh, request)
        );
    }

    @DeleteMapping("/{sohieudh}")
    public ResponseEntity<Void> delete(@PathVariable Integer sohieudh) {
        donhangService.delete(sohieudh);
        return ResponseEntity
                .noContent()
                .build();
    }
}