package com.example.demosieuthi.mapper;

import com.example.demosieuthi.dto.response.NhanvienResponse;
import com.example.demosieuthi.entity.Nhanvien;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface NhanvienMapper {

    @Mapping(
            source = "bophan.mabp",
            target = "mabp"
    )
    @Mapping(
            source = "bophan.tenbp",
            target = "tenbp"
    )
    NhanvienResponse toResponse(
            Nhanvien nhanvien
    );
}