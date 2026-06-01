package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.NguoicungcapRequest;
import com.example.demosieuthi.dto.response.NguoicungcapResponse;
import com.example.demosieuthi.dto.response.PageResponse;
import com.example.demosieuthi.service.NguoicungcapService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/nguoicungcap")

@RequiredArgsConstructor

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