package com.example.demosieuthi.mapper;

import com.example.demosieuthi.dto.response.KhachhangResponse;
import com.example.demosieuthi.entity.Khachhang;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface KhachhangMapper {

    KhachhangResponse toResponse(
            Khachhang khachhang
    );
}