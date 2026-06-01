package com.example.demosieuthi.service;

import com.example.demosieuthi.dto.request.BophanRequest;
import com.example.demosieuthi.dto.response.BophanResponse;
import com.example.demosieuthi.dto.response.PageResponse;


public interface BophanService {

    PageResponse<BophanResponse> getAll(
            Integer pageNumber,
            Integer pageSize
    );


    BophanResponse save(
            BophanRequest request
    );

    BophanResponse getById(
            Integer mabp
    );

    BophanResponse update(
            Integer mabp,
            BophanRequest request
    );

    void delete(
            Integer mabp
    );
}