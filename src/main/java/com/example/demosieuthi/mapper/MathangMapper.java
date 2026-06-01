package com.example.demosieuthi.mapper;

import com.example.demosieuthi.dto.response.MathangResponse;
import com.example.demosieuthi.entity.Mathang;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MathangMapper {

    @Mapping(
            source = "bophan.mabp",
            target = "mabp"
    )
    @Mapping(
            source = "bophan.tenbp",
            target = "tenbp"
    )
    MathangResponse toResponse(
            Mathang mathang
    );
}