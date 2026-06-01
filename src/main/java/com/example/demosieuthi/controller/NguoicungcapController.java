package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.NguoicungcapRequest;
import com.example.demosieuthi.dto.response.NguoicungcapResponse;
import com.example.demosieuthi.dto.response.PageResponse;
import com.example.demosieuthi.service.NguoicungcapService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/nguoicungcap")
public class NguoicungcapController {

    private final NguoicungcapService nguoicungcapService;

    @GetMapping
    public PageResponse<NguoicungcapResponse> getAll(

            @RequestParam(defaultValue = "0")
            Integer pageNumber,

            @RequestParam(defaultValue = "10")
            Integer pageSize

    ) {

        return nguoicungcapService.getAll(
                pageNumber,
                pageSize
        );
    }

    @PostMapping
    public ResponseEntity<NguoicungcapResponse> save(
            @Valid
            @RequestBody
            NguoicungcapRequest request
    ) {

        NguoicungcapResponse response = nguoicungcapService.save(
                request
        );
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{mancc}")
    public ResponseEntity<NguoicungcapResponse> getById(
            @PathVariable Integer mancc
    ) {

        return ResponseEntity.ok(
                nguoicungcapService.getById(
                        mancc
                )
        );
    }

    @PutMapping("/{mancc}")
    public ResponseEntity<NguoicungcapResponse> update(
            @PathVariable Integer mancc,

            @Valid
            @RequestBody
            NguoicungcapRequest request
    ) {

        return ResponseEntity.ok(
                nguoicungcapService.update(mancc, request)
        );
    }

    @DeleteMapping("/{mancc}")
    public ResponseEntity<Void> delete(
            @PathVariable Integer mancc
    ) {
        nguoicungcapService.delete(mancc);
        return ResponseEntity
                .noContent()
                .build();

    }
}