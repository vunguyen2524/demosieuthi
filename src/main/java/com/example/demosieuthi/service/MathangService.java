package com.example.demosieuthi.service;

import com.example.demosieuthi.dto.request.MathangRequest;
import com.example.demosieuthi.dto.response.MathangResponse;
import com.example.demosieuthi.dto.response.PageResponse;


public interface MathangService {

    PageResponse<MathangResponse> getAll(
            Integer pageNumber,
            Integer pageSize
    );

    MathangResponse save(
            MathangRequest request
    );

    MathangResponse getById(
            Integer masmh
    );

    MathangResponse update(
            Integer masmh,
            MathangRequest request
    );

    void delete(
            Integer masmh
    );
}