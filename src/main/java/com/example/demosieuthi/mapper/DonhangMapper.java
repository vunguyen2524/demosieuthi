package com.example.demosieuthi.mapper;

import com.example.demosieuthi.dto.response.DonhangResponse;
import com.example.demosieuthi.entity.Donhang;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DonhangMapper {

    @Mapping(
            source = "khachhang.makh",
            target = "makh"
    )
    @Mapping(
            source = "khachhang.tenkh",
            target = "tenkh"
    )
    DonhangResponse toResponse(
            Donhang donhang
    );
}