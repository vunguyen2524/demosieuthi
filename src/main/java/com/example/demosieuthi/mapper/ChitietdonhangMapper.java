package com.example.demosieuthi.mapper;

import com.example.demosieuthi.dto.response.ChitietdonhangResponse;
import com.example.demosieuthi.entity.Chitietdonhang;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ChitietdonhangMapper {

    @Mapping(
            source = "donhang.sohieudh",
            target = "sohieudh"
    )

    @Mapping(
            source = "donhang.ngaydh",
            target = "ngaydh"
    )

    @Mapping(
            source = "mathang.masmh",
            target = "masmh"
    )

    @Mapping(
            source = "mathang.tenmh",
            target = "tenmh"
    )

    @Mapping(
            source = "dongia",
            target = "gia"
    )

    ChitietdonhangResponse toResponse(
            Chitietdonhang chitietdonhang
    );
}