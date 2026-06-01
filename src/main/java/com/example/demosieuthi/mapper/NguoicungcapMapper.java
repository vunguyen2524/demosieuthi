package com.example.demosieuthi.mapper;

import com.example.demosieuthi.dto.response.NguoicungcapResponse;
import com.example.demosieuthi.entity.Nguoicungcap;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface NguoicungcapMapper {

    NguoicungcapResponse toResponse(
            Nguoicungcap nguoicungcap
    );
}