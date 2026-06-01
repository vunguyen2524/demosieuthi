package com.example.demosieuthi.service;

import com.example.demosieuthi.dto.request.DonhangRequest;
import com.example.demosieuthi.dto.response.DonhangResponse;
import com.example.demosieuthi.dto.response.PageResponse;


public interface DonhangService {

    PageResponse<DonhangResponse> getAll(
            Integer pageNumber,
            Integer pageSize
    );

    DonhangResponse save(
            DonhangRequest request
    );

    DonhangResponse getById(
            Integer sohieudh
    );

    DonhangResponse update(
            Integer sohieudh,
            DonhangRequest request
    );

    void delete(
            Integer sohieudh
    );
}