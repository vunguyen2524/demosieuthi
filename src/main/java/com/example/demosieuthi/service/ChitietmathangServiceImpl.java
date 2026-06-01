package com.example.demosieuthi.service;

import com.example.demosieuthi.dto.request.ChitietmathangRequest;
import com.example.demosieuthi.dto.response.ChitietmathangResponse;
import com.example.demosieuthi.dto.response.PageResponse;
import com.example.demosieuthi.entity.Chitietmathang;
import com.example.demosieuthi.entity.Mathang;
import com.example.demosieuthi.entity.Nguoicungcap;
import com.example.demosieuthi.exception.AppException;
import com.example.demosieuthi.exception.ErrorCode;
import com.example.demosieuthi.mapper.ChitietmathangMapper;
import com.example.demosieuthi.repository.ChitietmathangRepository;
import com.example.demosieuthi.repository.MathangRepository;
import com.example.demosieuthi.repository.NguoicungcapRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class ChitietmathangServiceImpl implements ChitietmathangService {
    private final ChitietmathangRepository chitietmathangRepository;
    private final MathangRepository mathangRepository;
    private final NguoicungcapRepository nguoicungcapRepository;
    private final ChitietmathangMapper chitietmathangMapper;

    @Override
    public PageResponse<ChitietmathangResponse> getAll(
            Integer pageNumber,
            Integer pageSize
    ) {

        Pageable pageable =
                PageRequest.of(
                        pageNumber,
                        pageSize
                );

        Page<ChitietmathangResponse> page =
                chitietmathangRepository.findAll(pageable)
                        .map(chitietmathangMapper::toResponse);

        return PageResponse.from(page);
    }

    @Override
    public ChitietmathangResponse save(ChitietmathangRequest request) {
        Chitietmathang chitietmathang = new Chitietmathang();
        Mathang mathang = mathangRepository.findById(request.getMamh()).orElseThrow(
                () -> new AppException(
                        ErrorCode.PRODUCT_NOT_FOUND
                )
        );

        Nguoicungcap nguoicungcap = nguoicungcapRepository.findById(request.getMancc()).orElseThrow(
                () -> new AppException(
                        ErrorCode.SUPPLIER_NOT_FOUND
                )
        );

        chitietmathang.setMathang(mathang);
        chitietmathang.setNguoicungcap(nguoicungcap);
        chitietmathang.setGia(request.getGia());
        Chitietmathang saved = chitietmathangRepository.save(chitietmathang);
        return chitietmathangMapper.toResponse(saved);
    }

    @Override
    public ChitietmathangResponse getById(Long id) {
        Chitietmathang chitietmathang = chitietmathangRepository.findById(id).orElseThrow(
                () -> new AppException(
                        ErrorCode.PRODUCT_DETAIL_NOT_FOUND
                )
        );

        return chitietmathangMapper.toResponse(chitietmathang);
    }

    @Override
    public ChitietmathangResponse update(Long id, ChitietmathangRequest request) {
        Chitietmathang oldChitietmathang = chitietmathangRepository.findById(id).orElseThrow(
                () -> new AppException(
                        ErrorCode.PRODUCT_DETAIL_NOT_FOUND
                )
        );

        Mathang mathang = mathangRepository.findById(request.getMamh()).orElseThrow(
                () -> new AppException(
                        ErrorCode.PRODUCT_NOT_FOUND
                )
        );

        Nguoicungcap nguoicungcap = nguoicungcapRepository.findById(request.getMancc()).orElseThrow(
                () -> new AppException(
                        ErrorCode.SUPPLIER_NOT_FOUND
                )
        );

        oldChitietmathang.setMathang(mathang);
        oldChitietmathang.setNguoicungcap(nguoicungcap);
        oldChitietmathang.setGia(request.getGia());
        Chitietmathang updated = chitietmathangRepository.save(oldChitietmathang);
        return chitietmathangMapper.toResponse(updated);
    }

    @Override
    public void delete(Long id) {
        Chitietmathang chitietmathang = chitietmathangRepository.findById(id).orElseThrow(
                () -> new AppException(
                        ErrorCode.PRODUCT_DETAIL_NOT_FOUND
                )
        );
        chitietmathangRepository.delete(chitietmathang);
    }


}