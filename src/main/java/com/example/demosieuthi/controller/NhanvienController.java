package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.NhanvienRequest;
import com.example.demosieuthi.dto.response.NhanvienResponse;
import com.example.demosieuthi.dto.response.PageResponse;
import com.example.demosieuthi.service.NhanvienService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor

@RequestMapping("/nhanvien")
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
    public ResponseEntity<NhanvienResponse>
    save(
            @Valid
            @RequestBody
            NhanvienRequest request
    ) {

        NhanvienResponse response =
                nhanvienService.save(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{manv}")
    public ResponseEntity<NhanvienResponse>
    getById(
            @PathVariable Integer manv
    ) {

        return ResponseEntity.ok(
                nhanvienService.getById(manv)
        );
    }

    @PutMapping("/{manv}")
    public ResponseEntity<NhanvienResponse>
    update(
            @PathVariable Integer manv,
            @Valid
            @RequestBody NhanvienRequest request
    ) {

        return ResponseEntity.ok(
                nhanvienService.update(
                        manv,
                        request
                )
        );
    }

    @DeleteMapping("/{manv}")
    public ResponseEntity<Void>
    delete(
            @PathVariable Integer manv
    ) {

        nhanvienService.delete(manv);

        return ResponseEntity
                .noContent()
                .build();
    }
}

