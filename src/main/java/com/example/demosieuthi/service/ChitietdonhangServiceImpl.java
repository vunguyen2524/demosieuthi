package com.example.demosieuthi.service;
import com.example.demosieuthi.dto.request.ChitietdonhangRequest;
import com.example.demosieuthi.dto.response.ChitietdonhangResponse;
import com.example.demosieuthi.dto.response.ChitietmathangResponse;
import com.example.demosieuthi.dto.response.PageResponse;
import com.example.demosieuthi.entity.Chitietdonhang;
import com.example.demosieuthi.entity.Donhang;
import com.example.demosieuthi.entity.Mathang;
import com.example.demosieuthi.repository.ChitietdonhangRepository;
import com.example.demosieuthi.repository.DonhangRepository;
import com.example.demosieuthi.repository.MathangRepository;
import com.example.demosieuthi.mapper.ChitietdonhangMapper;
import com.example.demosieuthi.exception.AppException;
import com.example.demosieuthi.exception.ErrorCode;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class ChitietdonhangServiceImpl implements ChitietdonhangService {
    private final ChitietdonhangRepository chitietdonhangRepository;
    private final DonhangRepository donhangRepository;
    private final MathangRepository mathangRepository;
    private final ChitietdonhangMapper chitietdonhangMapper;

    @Override
    public PageResponse<ChitietdonhangResponse> getAll(
            Integer pageNumber,
            Integer pageSize
    ) {

        Pageable pageable =
                PageRequest.of(
                        pageNumber,
                        pageSize
                );

        Page<ChitietdonhangResponse> page =
                chitietdonhangRepository.findAll(pageable)
                        .map(chitietdonhangMapper::toResponse);

        return PageResponse.from(page);
    }

    @Override
    public ChitietdonhangResponse save(ChitietdonhangRequest request){
        Chitietdonhang chitietdonhang = new Chitietdonhang();
        Mathang mathang = mathangRepository.findById(request.getMasmh()).orElseThrow(
                ()-> new AppException(
                        ErrorCode.PRODUCT_NOT_FOUND
                )
        );

        Donhang donhang = donhangRepository.findById(request.getSohieudh()).orElseThrow(
                ()-> new AppException(
                        ErrorCode.ORDER_NOT_FOUND
                )
        );

        chitietdonhang.setMathang(mathang);
        chitietdonhang.setDonhang(donhang);
        chitietdonhang.setSoluong(request.getSoluong());
        chitietdonhang.setDongia(request.getDongia());
        Chitietdonhang saved = chitietdonhangRepository.save(chitietdonhang);
        return chitietdonhangMapper.toResponse(saved);
    }

    @Override
    public ChitietdonhangResponse getById(Long id){
        Chitietdonhang chitietdonhang = chitietdonhangRepository.findById(id).orElseThrow(
                ()-> new AppException(
                        ErrorCode.ORDER_DETAIL_NOT_FOUND
                )
        );

        return chitietdonhangMapper.toResponse(chitietdonhang);
    }

    @Override
    public ChitietdonhangResponse update(Long id, ChitietdonhangRequest request){
        Chitietdonhang oldChitietdonhang = chitietdonhangRepository.findById(id).orElseThrow(
                ()-> new AppException(
                        ErrorCode.ORDER_DETAIL_NOT_FOUND
                )
        );

        Mathang mathang = mathangRepository.findById(request.getMasmh()).orElseThrow(
                ()-> new AppException(
                        ErrorCode.PRODUCT_NOT_FOUND
                )
        );

        Donhang donhang = donhangRepository.findById(request.getSohieudh()).orElseThrow(
                ()-> new AppException(
                        ErrorCode.ORDER_NOT_FOUND
                )
        );

        oldChitietdonhang.setMathang(mathang);
        oldChitietdonhang.setDonhang(donhang);
        oldChitietdonhang.setDongia(request.getDongia());
        oldChitietdonhang.setSoluong(request.getSoluong());
        Chitietdonhang updated = chitietdonhangRepository.save(oldChitietdonhang);
        return chitietdonhangMapper.toResponse(updated);
    }

    @Override
    public void delete(Long id){
        Chitietdonhang chitietdonhang = chitietdonhangRepository.findById(id).orElseThrow(
                ()-> new AppException(
                        ErrorCode.ORDER_DETAIL_NOT_FOUND
                )
        );
        chitietdonhangRepository.delete(chitietdonhang);
    }

}