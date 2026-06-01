package com.example.demosieuthi.service;

import com.example.demosieuthi.dto.request.ChitietmathangRequest;
import com.example.demosieuthi.dto.response.ChitietmathangResponse;
import com.example.demosieuthi.dto.response.PageResponse;


public interface ChitietmathangService {

    PageResponse<ChitietmathangResponse> getAll(
            Integer pageNumber,
            Integer pageSize
    );

    ChitietmathangResponse save(
            ChitietmathangRequest request
    );

    ChitietmathangResponse getById(
            Long id
    );

    ChitietmathangResponse update(
            Long id,
            ChitietmathangRequest request
    );

    void delete(
            Long id
    );

}