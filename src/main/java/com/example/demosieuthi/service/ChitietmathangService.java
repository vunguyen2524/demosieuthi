package com.example.demosieuthi.service;

import com.example.demosieuthi.dto.request.ChitietmathangRequest;
import com.example.demosieuthi.dto.response.ChitietmathangResponse;
import com.example.demosieuthi.entity.Chitietmathang;
import com.example.demosieuthi.entity.Mathang;
import com.example.demosieuthi.entity.Nguoicungcap;

import com.example.demosieuthi.repository.ChitietmathangRepository;
import com.example.demosieuthi.repository.MathangRepository;
import com.example.demosieuthi.repository.NguoicungcapRepository;
import com.example.demosieuthi.exception.AppException;
import com.example.demosieuthi.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChitietmathangService {
    private final ChitietmathangRepository chitietmathangRepository;
    private final MathangRepository mathangRepository;
    private final NguoicungcapRepository nguoicungcapRepository;

    public List<ChitietmathangResponse> getAll(){
        return chitietmathangRepository.findAll().stream().map(this::convertToResponse).toList();

    }

    public ChitietmathangResponse save(ChitietmathangRequest request){
        Chitietmathang chitietmathang = new Chitietmathang();
        Mathang mathang = mathangRepository.findById(request.getMamh()).orElseThrow(
                ()-> new AppException(
                        ErrorCode.PRODUCT_NOT_FOUND
                )
        );

        Nguoicungcap nguoicungcap = nguoicungcapRepository.findById(request.getMancc()).orElseThrow(
                ()-> new AppException(
                        ErrorCode.SUPPLIER_NOT_FOUND
                )
        );

        chitietmathang.setMathang(mathang);
        chitietmathang.setNguoicungcap(nguoicungcap);
        chitietmathang.setGia(request.getGia());
        Chitietmathang saved = chitietmathangRepository.save(chitietmathang);
        return convertToResponse(saved);
    }
        public ChitietmathangResponse getById(Long id){
            Chitietmathang chitietmathang = chitietmathangRepository.findById(id).orElseThrow(
                    ()-> new AppException(
                            ErrorCode.PRODUCT_DETAIL_NOT_FOUND
                    )
            );

            return convertToResponse(chitietmathang);
        }
        public ChitietmathangResponse update(Long id, ChitietmathangRequest request){
            Chitietmathang oldChitietmathang = chitietmathangRepository.findById(id).orElseThrow(
                    ()-> new AppException(
                            ErrorCode.PRODUCT_DETAIL_NOT_FOUND
                    )
            );

            Mathang mathang = mathangRepository.findById(request.getMamh()).orElseThrow(
                    ()-> new AppException(
                            ErrorCode.PRODUCT_NOT_FOUND
                    )
            );

            Nguoicungcap nguoicungcap = nguoicungcapRepository.findById(request.getMancc()).orElseThrow(
                    ()-> new AppException(
                            ErrorCode.SUPPLIER_NOT_FOUND
                    )
            );

            oldChitietmathang.setMathang(mathang);
            oldChitietmathang.setNguoicungcap(nguoicungcap);
            oldChitietmathang.setGia(request.getGia());
            Chitietmathang updated = chitietmathangRepository.save(oldChitietmathang);
            return convertToResponse(updated);
        }
        public void delete(Long id){
            Chitietmathang chitietmathang = chitietmathangRepository.findById(id).orElseThrow(
                    ()-> new AppException(
                            ErrorCode.PRODUCT_DETAIL_NOT_FOUND
                    )
                    );
            chitietmathangRepository.delete(chitietmathang);
        }

    private  ChitietmathangResponse convertToResponse(Chitietmathang chitietmathang){
        ChitietmathangResponse response = new ChitietmathangResponse();
        response.setId(chitietmathang.getId());
        response.setGia(chitietmathang.getGia());
        response.setTenncc(chitietmathang.getNguoicungcap().getTenncc());
        response.setMancc(chitietmathang.getNguoicungcap().getMancc());
        response.setTenmh(chitietmathang.getMathang().getTenmh());
        response.setMasmh(chitietmathang.getMathang().getMasmh());
        return response;

    }
}