package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.NguoicungcapRequest;
import com.example.demosieuthi.dto.response.NguoicungcapResponse;
import com.example.demosieuthi.service.NguoicungcapService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/nguoicungcap")

@RequiredArgsConstructor

public class NguoicungcapController {

    private final NguoicungcapService nguoicungcapService;

    @GetMapping
    public List<NguoicungcapResponse> getAll() {

        return nguoicungcapService.getAll();
    }

    @PostMapping
    public NguoicungcapResponse save(
            @Valid
            @RequestBody
            NguoicungcapRequest request
    ) {

        return nguoicungcapService.save(
                request
        );
    }

    @GetMapping("/{mancc}")
    public NguoicungcapResponse getById(
            @PathVariable Integer mancc
    ) {

        return nguoicungcapService.getById(
                mancc
        );
    }

    @PutMapping("/{mancc}")
    public NguoicungcapResponse update(
            @PathVariable Integer mancc,

            @Valid
            @RequestBody
            NguoicungcapRequest request
    ) {

        return nguoicungcapService.update(
                mancc,
                request
        );
    }

    @DeleteMapping("/{mancc}")
    public void delete(
            @PathVariable Integer mancc
    ) {

        nguoicungcapService.delete(
                mancc
        );
    }
}