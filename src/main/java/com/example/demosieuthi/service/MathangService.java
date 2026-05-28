package com.example.demosieuthi.service;

import com.example.demosieuthi.dto.request.MathangRequest;
import com.example.demosieuthi.entity.Bophan;
import com.example.demosieuthi.entity.Mathang;
import com.example.demosieuthi.repository.BophanRepository;
import com.example.demosieuthi.repository.MathangRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MathangService {

    private final MathangRepository mathangRepository;

    private final BophanRepository bophanRepository;

    public MathangService(
            MathangRepository mathangRepository,
            BophanRepository bophanRepository
    ){
        this.mathangRepository =
                mathangRepository;

        this.bophanRepository =
                bophanRepository;
    }

    public List<Mathang> getAll(){

        return mathangRepository.findAll();
    }

    public Mathang save(
            MathangRequest request
    ){

        Bophan bophan =
                bophanRepository
                        .findById(
                                request.getMabp()
                        )
                        .orElse(null);

        if(bophan == null){
            return null;
        }

        Mathang mathang =
                new Mathang();

        mathang.setTenmh(
                request.getTenmh()
        );

        mathang.setBophan(
                bophan
        );

        return mathangRepository.save(
                mathang
        );
    }

    public Mathang getById(
            Integer masmh
    ){

        return mathangRepository
                .findById(masmh)
                .orElse(null);
    }

    public Mathang update(
            Integer masmh,
            MathangRequest request
    ){

        Mathang oldMathang =
                mathangRepository
                        .findById(masmh)
                        .orElse(null);

        if(oldMathang == null){
            return null;
        }

        Bophan bophan =
                bophanRepository
                        .findById(
                                request.getMabp()
                        )
                        .orElse(null);

        if(bophan == null){
            return null;
        }

        oldMathang.setTenmh(
                request.getTenmh()
        );

        oldMathang.setBophan(
                bophan
        );

        return mathangRepository.save(
                oldMathang
        );
    }

    public String delete(
            Integer masmh
    ){

        Mathang mathang =
                mathangRepository
                        .findById(masmh)
                        .orElse(null);

        if(mathang == null){
            return "Khong tim thay mat hang!";
        }

        mathangRepository.delete(
                mathang
        );

        return "Xoa thanh cong!";
    }
}