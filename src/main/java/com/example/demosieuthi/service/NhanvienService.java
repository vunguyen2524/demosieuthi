package com.example.demosieuthi.service;
import com.example.demosieuthi.dto.request.NhanvienRequest;
import com.example.demosieuthi.dto.response.NhanvienResponse;
import com.example.demosieuthi.dto.response.PageResponse;
import org.springframework.data.domain.Page;


public interface NhanvienService {

    PageResponse<NhanvienResponse> getAll(
            Integer pageNumber,
            Integer pageSize
    );

    NhanvienResponse save(
            NhanvienRequest request
    );

    NhanvienResponse getById(
            Integer manv
    );

    NhanvienResponse update(
            Integer manv,
            NhanvienRequest request
    );

    void delete(
            Integer manv
    );
}