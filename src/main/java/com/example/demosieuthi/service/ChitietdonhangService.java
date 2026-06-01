package com.example.demosieuthi.service;

import com.example.demosieuthi.dto.request.ChitietdonhangRequest;
import com.example.demosieuthi.dto.response.ChitietdonhangResponse;
import com.example.demosieuthi.dto.response.PageResponse;


public interface ChitietdonhangService {

    PageResponse<ChitietdonhangResponse> getAll(
            Integer pageNumber,
            Integer pageSize
    );

    ChitietdonhangResponse save(
            ChitietdonhangRequest request
    );

    ChitietdonhangResponse getById(
            Long id
    );

    ChitietdonhangResponse update(
            Long id,
            ChitietdonhangRequest request
    );

    void delete(
            Long id
    );
}