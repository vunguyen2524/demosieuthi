package com.example.demosieuthi.service;

import com.example.demosieuthi.dto.request.DonhangRequest;
import com.example.demosieuthi.entity.Donhang;
import com.example.demosieuthi.entity.Khachhang;
import com.example.demosieuthi.repository.DonhangRepository;
import com.example.demosieuthi.repository.KhachhangRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonhangService {

    private final
    KhachhangRepository
            khachhangRepository;

    private final
    DonhangRepository
            donhangRepository;

    public DonhangService(
            KhachhangRepository
                    khachhangRepository,
            DonhangRepository
                    donhangRepository
    ){
        this.khachhangRepository =
                khachhangRepository;

        this.donhangRepository =
                donhangRepository;
    }

    public List<Donhang> getAll(){

        return donhangRepository.findAll();
    }

    public Donhang save(
            DonhangRequest request
    ){

        Khachhang khachhang =
                khachhangRepository
                        .findById(
                                request.getMakh()
                        )
                        .orElse(null);

        if(khachhang == null){
            return null;
        }

        Donhang donhang =
                new Donhang();

        donhang.setNgaydh(
                request.getNgaydh()
        );

        donhang.setKhachhang(
                khachhang
        );

        return donhangRepository.save(
                donhang
        );
    }

    public Donhang getById(
            Integer sohieudh
    ){

        return donhangRepository
                .findById(sohieudh)
                .orElse(null);
    }

    public Donhang update(
            Integer sohieudh,
            DonhangRequest request
    ){

        Donhang oldDonhang =
                donhangRepository
                        .findById(sohieudh)
                        .orElse(null);

        if(oldDonhang == null){
            return null;
        }

        Khachhang khachhang =
                khachhangRepository
                        .findById(
                                request.getMakh()
                        )
                        .orElse(null);

        if(khachhang == null){
            return null;
        }

        oldDonhang.setNgaydh(
                request.getNgaydh()
        );

        oldDonhang.setKhachhang(
                khachhang
        );

        return donhangRepository.save(
                oldDonhang
        );
    }

    public String delete(
            Integer sohieudh
    ){

        Donhang donhang =
                donhangRepository
                        .findById(sohieudh)
                        .orElse(null);

        if(donhang == null){
            return "Khong tim thay don dat hang";
        }

        donhangRepository.delete(
                donhang
        );

        return "Xoa thanh cong!";
    }
}