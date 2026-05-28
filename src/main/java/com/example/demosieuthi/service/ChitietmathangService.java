package com.example.demosieuthi.service;

import com.example.demosieuthi.dto.request.ChitietmathangRequest;
import com.example.demosieuthi.entity.Chitietmathang;
import com.example.demosieuthi.entity.Mathang;
import com.example.demosieuthi.entity.Nguoicungcap;

import com.example.demosieuthi.repository.ChitietmathangRepository;
import com.example.demosieuthi.repository.MathangRepository;
import com.example.demosieuthi.repository.NguoicungcapRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChitietmathangService {

    private final
    ChitietmathangRepository
            chitietmathangRepository;

    private final
    MathangRepository
            mathangRepository;

    private final
    NguoicungcapRepository
            nguoicungcapRepository;

    public ChitietmathangService(
            ChitietmathangRepository
                    chitietmathangRepository,

            MathangRepository
                    mathangRepository,

            NguoicungcapRepository
                    nguoicungcapRepository
    ){

        this.chitietmathangRepository =
                chitietmathangRepository;

        this.mathangRepository =
                mathangRepository;

        this.nguoicungcapRepository =
                nguoicungcapRepository;
    }

    public List<Chitietmathang> getAll(){

        return chitietmathangRepository.findAll();
    }

    public Chitietmathang save(
            ChitietmathangRequest request
    ){

        Nguoicungcap nguoicungcap =
                nguoicungcapRepository
                        .findById(
                                request.getMancc()
                        )
                        .orElse(null);

        if(nguoicungcap == null){
            return null;
        }

        Mathang mathang =
                mathangRepository
                        .findById(
                                request.getMamh()
                        )
                        .orElse(null);

        if(mathang == null){
            return null;
        }

        Chitietmathang chitietmathang =
                new Chitietmathang();

        chitietmathang.setGia(
                request.getGia()
        );

        chitietmathang.setMathang(
                mathang
        );

        chitietmathang.setNguoicungcap(
                nguoicungcap
        );

        return chitietmathangRepository.save(
                chitietmathang
        );
    }

    public Chitietmathang getById(
            Long id
    ){

        return chitietmathangRepository
                .findById(id)
                .orElse(null);
    }

    public Chitietmathang update(
            Long id,
            ChitietmathangRequest request
    ){

        Chitietmathang oldChitietmathang =
                chitietmathangRepository
                        .findById(id)
                        .orElse(null);

        if(oldChitietmathang == null){
            return null;
        }

        Nguoicungcap nguoicungcap =
                nguoicungcapRepository
                        .findById(
                                request.getMancc()
                        )
                        .orElse(null);

        if(nguoicungcap == null){
            return null;
        }

        Mathang mathang =
                mathangRepository
                        .findById(
                                request.getMamh()
                        )
                        .orElse(null);

        if(mathang == null){
            return null;
        }

        oldChitietmathang.setGia(
                request.getGia()
        );

        oldChitietmathang.setMathang(
                mathang
        );

        oldChitietmathang.setNguoicungcap(
                nguoicungcap
        );

        return chitietmathangRepository.save(
                oldChitietmathang
        );
    }

    public String delete(
            Long id
    ){

        Chitietmathang chitietmathang =
                chitietmathangRepository
                        .findById(id)
                        .orElse(null);

        if(chitietmathang == null){
            return "Khong tim thay!";
        }

        chitietmathangRepository.delete(
                chitietmathang
        );

        return "Xoa thanh cong!";
    }
}