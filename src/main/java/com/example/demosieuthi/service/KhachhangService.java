package com.example.demosieuthi.service;

import com.example.demosieuthi.dto.request.KhachhangRequest;
import com.example.demosieuthi.entity.Khachhang;
import com.example.demosieuthi.repository.KhachhangRepository;
import com.example.demosieuthi.dto.response.KhachhangResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.demosieuthi.exception.AppException;
import com.example.demosieuthi.exception.ErrorCode;
import java.util.List;

@Service
@RequiredArgsConstructor
public class KhachhangService {
    private final KhachhangRepository khachhangRepository;


    public List<KhachhangResponse> getAll(){
        return khachhangRepository.findAll().stream().map(this::convertToResponse).toList();
    }

    public KhachhangResponse save(KhachhangRequest request){
        Khachhang khachhang = new Khachhang();
        khachhang.setTenkh(request.getTenkh());
        khachhang.setDiachi(request.getDiachi());
        Khachhang saved = khachhangRepository.save(khachhang);
        return convertToResponse(saved);
    }

    public KhachhangResponse getById(Integer makh){
        Khachhang khachhang = khachhangRepository.findById(makh).orElseThrow(
                ()-> new AppException(
                        ErrorCode.CUSTOMER_NOT_FOUND
                )
        );

        return convertToResponse(khachhang);
    }

    public KhachhangResponse update(Integer makh, KhachhangRequest request){
        Khachhang oldKhachhang = khachhangRepository.findById(makh).orElseThrow(
                ()-> new AppException(
                        ErrorCode.CUSTOMER_NOT_FOUND
                )
        );

        oldKhachhang.setTenkh(request.getTenkh());
        oldKhachhang.setDiachi(request.getDiachi());
        Khachhang updated = khachhangRepository.save(oldKhachhang);
        return convertToResponse(updated);


    }

    public void delete(Integer makh){
        Khachhang khachhang = khachhangRepository.findById(makh).orElseThrow(
                () -> new AppException(
                        ErrorCode.CUSTOMER_NOT_FOUND
                ) );
        khachhangRepository.delete(khachhang);
    }



    private KhachhangResponse convertToResponse(Khachhang khachhang){
        KhachhangResponse response = new KhachhangResponse();
        response.setTenkh(khachhang.getTenkh());
        response.setDiachi(khachhang.getDiachi());
        response.setMakh(khachhang.getMakh());
        return response;
    }

}