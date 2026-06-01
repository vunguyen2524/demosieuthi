package com.example.demosieuthi.mapper;

import com.example.demosieuthi.dto.response.BophanResponse;
import com.example.demosieuthi.entity.Bophan;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BophanMapper {

    BophanResponse toResponse(
            Bophan bophan
    );
}