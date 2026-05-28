package com.example.demosieuthi.service;

import com.example.demosieuthi.dto.request.ChitietdonhangRequest;

import com.example.demosieuthi.entity.Chitietdonhang;
import com.example.demosieuthi.entity.Donhang;
import com.example.demosieuthi.entity.Mathang;

import com.example.demosieuthi.repository.ChitietdonhangRepository;
import com.example.demosieuthi.repository.DonhangRepository;
import com.example.demosieuthi.repository.MathangRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChitietdonhangService {

    private final
    ChitietdonhangRepository
            chitietdonhangRepository;

    private final
    DonhangRepository
            donhangRepository;

    private final
    MathangRepository
            mathangRepository;

    public ChitietdonhangService(
            ChitietdonhangRepository
                    chitietdonhangRepository,

            DonhangRepository
                    donhangRepository,

            MathangRepository
                    mathangRepository
    ){

        this.chitietdonhangRepository =
                chitietdonhangRepository;

        this.donhangRepository =
                donhangRepository;

        this.mathangRepository =
                mathangRepository;
    }

    public List<Chitietdonhang> getAll(){

        return chitietdonhangRepository.findAll();
    }

    public Chitietdonhang save(
            ChitietdonhangRequest request
    ){

        Donhang donhang =
                donhangRepository
                        .findById(
                                request.getSohieudh()
                        )
                        .orElse(null);

        if(donhang == null){
            return null;
        }

        Mathang mathang =
                mathangRepository
                        .findById(
                                request.getMasmh()
                        )
                        .orElse(null);

        if(mathang == null){
            return null;
        }

        Chitietdonhang chitietdonhang =
                new Chitietdonhang();

        chitietdonhang.setSoluong(
                request.getSoluong()
        );

        chitietdonhang.setDongia(
                request.getDongia()
        );

        chitietdonhang.setDonhang(
                donhang
        );

        chitietdonhang.setMathang(
                mathang
        );

        return chitietdonhangRepository.save(
                chitietdonhang
        );
    }

    public Chitietdonhang getById(
            Long id
    ){

        return chitietdonhangRepository
                .findById(id)
                .orElse(null);
    }

    public Chitietdonhang update(
            Long id,
            ChitietdonhangRequest request
    ){

        Chitietdonhang oldChitietdonhang =
                chitietdonhangRepository
                        .findById(id)
                        .orElse(null);

        if(oldChitietdonhang == null){
            return null;
        }

        Donhang donhang =
                donhangRepository
                        .findById(
                                request.getSohieudh()
                        )
                        .orElse(null);

        if(donhang == null){
            return null;
        }

        Mathang mathang =
                mathangRepository
                        .findById(
                                request.getMasmh()
                        )
                        .orElse(null);

        if(mathang == null){
            return null;
        }

        oldChitietdonhang.setSoluong(
                request.getSoluong()
        );

        oldChitietdonhang.setDongia(
                request.getDongia()
        );

        oldChitietdonhang.setDonhang(
                donhang
        );

        oldChitietdonhang.setMathang(
                mathang
        );

        return chitietdonhangRepository.save(
                oldChitietdonhang
        );
    }

    public String delete(
            Long id
    ){

        Chitietdonhang chitietdonhang =
                chitietdonhangRepository
                        .findById(id)
                        .orElse(null);

        if(chitietdonhang == null){
            return "Khong tim thay";
        }

        chitietdonhangRepository.delete(
                chitietdonhang
        );

        return "Xoa thanh cong!";
    }
}