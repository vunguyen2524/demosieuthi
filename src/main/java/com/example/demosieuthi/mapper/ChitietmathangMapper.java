package com.example.demosieuthi.mapper;

import com.example.demosieuthi.dto.response.ChitietmathangResponse;
import com.example.demosieuthi.entity.Chitietmathang;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ChitietmathangMapper {

    @Mapping(
            source = "mathang.masmh",
            target = "masmh"
    )

    @Mapping(
            source = "mathang.tenmh",
            target = "tenmh"
    )

    @Mapping(
            source = "nguoicungcap.mancc",
            target = "mancc"
    )

    @Mapping(
            source = "nguoicungcap.tenncc",
            target = "tenncc"
    )

    ChitietmathangResponse toResponse(
            Chitietmathang chitietmathang
    );
}