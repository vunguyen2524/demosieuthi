package com.example.demosieuthi.service;

import com.example.demosieuthi.dto.request.KhachhangRequest;
import com.example.demosieuthi.dto.response.PageResponse;
import com.example.demosieuthi.entity.Khachhang;
import com.example.demosieuthi.repository.KhachhangRepository;
import com.example.demosieuthi.dto.response.KhachhangResponse;
import com.example.demosieuthi.mapper.KhachhangMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.example.demosieuthi.exception.AppException;
import com.example.demosieuthi.exception.ErrorCode;
import java.util.List;

@Service
@RequiredArgsConstructor
public class KhachhangServiceImpl implements KhachhangService {
    private final KhachhangRepository khachhangRepository;
    private final KhachhangMapper khachhangMapper;

    @Override
    public PageResponse<KhachhangResponse> getAll(
            Integer pageNumber,
            Integer pageSize
    ) {

        Pageable pageable =
                PageRequest.of(
                        pageNumber,
                        pageSize
                );

        Page<KhachhangResponse> page =
                khachhangRepository.findAll(pageable)
                        .map(khachhangMapper::toResponse);

        return PageResponse.from(page);
    }
    @Override
    public KhachhangResponse save(KhachhangRequest request){
        Khachhang khachhang = new Khachhang();
        khachhang.setTenkh(request.getTenkh());
        khachhang.setDiachi(request.getDiachi());
        Khachhang saved = khachhangRepository.save(khachhang);
        return khachhangMapper.toResponse(saved);
    }
    @Override
    public KhachhangResponse getById(Integer makh){
        Khachhang khachhang = khachhangRepository.findById(makh).orElseThrow(
                ()-> new AppException(
                        ErrorCode.CUSTOMER_NOT_FOUND
                )
        );

        return khachhangMapper.toResponse(khachhang);
    }
    @Override
    public KhachhangResponse update(Integer makh, KhachhangRequest request){
        Khachhang oldKhachhang = khachhangRepository.findById(makh).orElseThrow(
                ()-> new AppException(
                        ErrorCode.CUSTOMER_NOT_FOUND
                )
        );

        oldKhachhang.setTenkh(request.getTenkh());
        oldKhachhang.setDiachi(request.getDiachi());
        Khachhang updated = khachhangRepository.save(oldKhachhang);
        return khachhangMapper.toResponse(updated);


    }

    @Override
    public void delete(Integer makh){
        Khachhang khachhang = khachhangRepository.findById(makh).orElseThrow(
                () -> new AppException(
                        ErrorCode.CUSTOMER_NOT_FOUND
                ) );
        khachhangRepository.delete(khachhang);
    }



}