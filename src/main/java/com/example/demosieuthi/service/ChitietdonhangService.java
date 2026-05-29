package com.example.demosieuthi.service;


import com.example.demosieuthi.dto.request.ChitietdonhangRequest;
import com.example.demosieuthi.dto.response.ChitietdonhangResponse;
import com.example.demosieuthi.entity.Chitietdonhang;

import com.example.demosieuthi.entity.Donhang;
import com.example.demosieuthi.entity.Mathang;

import com.example.demosieuthi.repository.ChitietdonhangRepository;
import com.example.demosieuthi.repository.DonhangRepository;
import com.example.demosieuthi.repository.MathangRepository;
import com.example.demosieuthi.exception.AppException;
import com.example.demosieuthi.exception.ErrorCode;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChitietdonhangService {
    private final ChitietdonhangRepository chitietdonhangRepository;
    private final DonhangRepository donhangRepository;
    private final MathangRepository mathangRepository;

    public List<ChitietdonhangResponse>  getAll(){
        return chitietdonhangRepository.findAll().stream().map(this::convertToResponse).toList();
    }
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
        return convertToResponse(saved);
    }
        public ChitietdonhangResponse getById(Long id){
            Chitietdonhang chitietdonhang = chitietdonhangRepository.findById(id).orElseThrow(
                    ()-> new AppException(
                            ErrorCode.ORDER_DETAIL_NOT_FOUND
                    )
            );

            return convertToResponse(chitietdonhang);
        }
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
            return convertToResponse(updated);
        }
        public void delete(Long id){
            Chitietdonhang chitietdonhang = chitietdonhangRepository.findById(id).orElseThrow(
                    ()-> new AppException(
                            ErrorCode.ORDER_DETAIL_NOT_FOUND
                    )
                    );
            chitietdonhangRepository.delete(chitietdonhang);
        }
    private ChitietdonhangResponse convertToResponse(Chitietdonhang chitietdonhang){
        ChitietdonhangResponse response = new ChitietdonhangResponse();
        response.setId(chitietdonhang.getId());
        response.setGia(chitietdonhang.getDongia());
        response.setSoluong(chitietdonhang.getSoluong());
        response.setSohieudh(chitietdonhang.getDonhang().getSohieudh());
        response.setMasmh(chitietdonhang.getMathang().getMasmh());
        response.setTenmh(chitietdonhang.getMathang().getTenmh());
        response.setNgaydh(chitietdonhang.getDonhang().getNgaydh());
        return response;
    }

}