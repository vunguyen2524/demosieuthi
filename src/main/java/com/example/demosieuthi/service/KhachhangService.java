package com.example.demosieuthi.service;

import com.example.demosieuthi.dto.request.KhachhangRequest;
import com.example.demosieuthi.entity.Khachhang;
import com.example.demosieuthi.repository.KhachhangRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KhachhangService {

    private final
    KhachhangRepository
            khachhangRepository;

    public KhachhangService(
            KhachhangRepository
                    khachhangRepository
    ){
        this.khachhangRepository =
                khachhangRepository;
    }

    public List<Khachhang> getAll(){

        return khachhangRepository.findAll();
    }

    public Khachhang save(
            KhachhangRequest request
    ){

        Khachhang khachhang =
                new Khachhang();

        khachhang.setTenkh(
                request.getTenkh()
        );

        khachhang.setDiachi(
                request.getDiachi()
        );

        return khachhangRepository.save(
                khachhang
        );
    }

    public Khachhang update(
            Integer makh,
            KhachhangRequest request
    ){

        Khachhang oldKhachhang =
                khachhangRepository
                        .findById(makh)
                        .orElse(null);

        if(oldKhachhang == null){
            return null;
        }

        oldKhachhang.setTenkh(
                request.getTenkh()
        );

        oldKhachhang.setDiachi(
                request.getDiachi()
        );

        return khachhangRepository.save(
                oldKhachhang
        );
    }

    public Khachhang getById(
            Integer makh
    ){

        return khachhangRepository
                .findById(makh)
                .orElse(null);
    }

    public String delete(
            Integer makh
    ){

        Khachhang khachhang =
                khachhangRepository
                        .findById(makh)
                        .orElse(null);

        if(khachhang == null){
            return "Khong xoa duoc";
        }

        khachhangRepository.delete(
                khachhang
        );

        return "Xoa thanh cong";
    }
}