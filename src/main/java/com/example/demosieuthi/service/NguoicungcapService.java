package com.example.demosieuthi.service;
import com.example.demosieuthi.dto.request.NguoicungcapRequest;
import com.example.demosieuthi.dto.response.NguoicungcapResponse;
import com.example.demosieuthi.dto.response.PageResponse;

import java.util.List;

public interface NguoicungcapService {

    PageResponse<NguoicungcapResponse> getAll(
            Integer pageNumber,
            Integer pageSize
    );

    NguoicungcapResponse save(
            NguoicungcapRequest request
    );

    NguoicungcapResponse getById(
            Integer mancc
    );

    NguoicungcapResponse update(
            Integer mancc,
            NguoicungcapRequest request
    );

    void delete(
            Integer mancc
    );

}