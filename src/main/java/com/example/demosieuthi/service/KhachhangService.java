package com.example.demosieuthi.service;

import com.example.demosieuthi.dto.request.KhachhangRequest;
import com.example.demosieuthi.dto.response.KhachhangResponse;
import com.example.demosieuthi.dto.response.PageResponse;


public interface KhachhangService {

    PageResponse<KhachhangResponse> getAll(
            Integer pageNumber,
            Integer pageSize
    );

    KhachhangResponse save(
            KhachhangRequest request
    );

    KhachhangResponse getById(
            Integer makh
    );

    KhachhangResponse update(
            Integer makh,
            KhachhangRequest request
    );

    void delete(
            Integer makh
    );
}