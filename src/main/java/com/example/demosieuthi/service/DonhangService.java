package com.example.demosieuthi.service;
import com.example.demosieuthi.dto.request.DonhangRequest;
import com.example.demosieuthi.dto.response.DonhangResponse;
import com.example.demosieuthi.entity.Donhang;
import com.example.demosieuthi.entity.Khachhang;
import com.example.demosieuthi.repository.DonhangRepository;
import com.example.demosieuthi.repository.KhachhangRepository;
import com.example.demosieuthi.exception.AppException;
import com.example.demosieuthi.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DonhangService {
    private final DonhangRepository donhangRepository;
    private final KhachhangRepository khachhangRepository;

    public List<DonhangResponse> getAll(){
        return donhangRepository.findAll().stream().map(this::convertToResponse).toList();
    }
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
        return convertToResponse(saved);
    }
    public DonhangResponse getById(Integer sohieudh){
        Donhang donhang = donhangRepository.findById(sohieudh).orElseThrow(
                ()-> new AppException(
                        ErrorCode.ORDER_NOT_FOUND
                )
        );

        return convertToResponse(donhang);
    }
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
        return convertToResponse(updated);
    }
    public void delete(Integer sohieudh){
        Donhang donhang = donhangRepository.findById(sohieudh).orElseThrow(
                ()-> new AppException(
                        ErrorCode.ORDER_NOT_FOUND
                )
                );
        donhangRepository.delete(donhang);

    }
    private DonhangResponse convertToResponse(Donhang donhang){
        DonhangResponse response = new DonhangResponse();
        response.setMakh(donhang.getKhachhang().getMakh());
        response.setTenkh(donhang.getKhachhang().getTenkh());
        response.setNgaydh(donhang.getNgaydh());
        response.setSohieudh(donhang.getSohieudh());
        return response;
    }
}