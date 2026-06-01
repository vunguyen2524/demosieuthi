package com.example.demosieuthi.service;
import com.example.demosieuthi.dto.request.DonhangRequest;
import com.example.demosieuthi.dto.response.DonhangResponse;
import com.example.demosieuthi.dto.response.PageResponse;
import com.example.demosieuthi.entity.Donhang;
import com.example.demosieuthi.entity.Khachhang;
import com.example.demosieuthi.repository.DonhangRepository;
import com.example.demosieuthi.repository.KhachhangRepository;
import com.example.demosieuthi.mapper.DonhangMapper;
import com.example.demosieuthi.exception.AppException;
import com.example.demosieuthi.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class DonhangServiceImpl implements DonhangService {
    private final DonhangRepository donhangRepository;
    private final KhachhangRepository khachhangRepository;
    private final DonhangMapper donhangMapper;

    @Override
    public PageResponse<DonhangResponse> getAll(
            Integer pageNumber,
            Integer pageSize
    ) {

        Pageable pageable =
                PageRequest.of(
                        pageNumber,
                        pageSize
                );

        Page<DonhangResponse> page =
                donhangRepository.findAll(pageable)
                        .map(donhangMapper::toResponse);

        return PageResponse.from(page);
    }

    @Override
    public DonhangResponse save(DonhangRequest request){
        Donhang donhang = new Donhang();
        Khachhang khachhang = khachhangRepository.findById(request.getMakh()).orElseThrow(
                ()-> new AppException(
                        ErrorCode.CUSTOMER_NOT_FOUND
                )
        );

        donhang.setKhachhang(khachhang);
        donhang.setNgaydh(request.getNgaydh());
        Donhang saved = donhangRepository.save(donhang);
        return donhangMapper.toResponse(saved);
    }

    @Override
    public DonhangResponse getById(Integer sohieudh){
        Donhang donhang = donhangRepository.findById(sohieudh).orElseThrow(
                ()-> new AppException(
                        ErrorCode.ORDER_NOT_FOUND
                )
        );

        return donhangMapper.toResponse(donhang);
    }

    @Override
    public DonhangResponse update(Integer sohieudh, DonhangRequest request){
        Donhang oldDonhang = donhangRepository.findById(sohieudh).orElseThrow(
                ()-> new AppException(
                        ErrorCode.ORDER_NOT_FOUND
                )
        );

        Khachhang khachhang = khachhangRepository.findById(request.getMakh()).orElseThrow(
                ()-> new AppException(
                        ErrorCode.CUSTOMER_NOT_FOUND
                )
        );

        oldDonhang.setKhachhang(khachhang);
        oldDonhang.setNgaydh(request.getNgaydh());

        Donhang updated = donhangRepository.save(oldDonhang);
        return donhangMapper.toResponse(updated);
    }

    @Override
    public void delete(Integer sohieudh){
        Donhang donhang = donhangRepository.findById(sohieudh).orElseThrow(
                ()-> new AppException(
                        ErrorCode.ORDER_NOT_FOUND
                )
        );
        donhangRepository.delete(donhang);

    }
}