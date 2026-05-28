package com.example.demosieuthi.service;

import com.example.demosieuthi.dto.request.BophanRequest;

import com.example.demosieuthi.entity.Bophan;

import com.example.demosieuthi.repository.BophanRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BophanService {

    private final BophanRepository bophanRepository;

    public BophanService(
            BophanRepository bophanRepository
    ){

        this.bophanRepository =
                bophanRepository;
    }

    public List<Bophan> getAll(){

        return bophanRepository.findAll();
    }

    public Bophan save(
            BophanRequest request
    ){

        Bophan bophan =
                new Bophan();

        bophan.setTenbp(
                request.getTenbp()
        );

        return bophanRepository.save(
                bophan
        );
    }

    public Bophan getById(
            Integer mabp
    ){

        return bophanRepository
                .findById(mabp)
                .orElse(null);
    }

    public Bophan update(
            Integer mabp,
            BophanRequest request
    ){

        Bophan oldBophan =
                bophanRepository
                        .findById(mabp)
                        .orElse(null);

        if(oldBophan == null){
            return null;
        }

        oldBophan.setTenbp(
                request.getTenbp()
        );

        return bophanRepository.save(
                oldBophan
        );
    }

    public String delete(
            Integer mabp
    ){

        Bophan bophan =
                bophanRepository
                        .findById(mabp)
                        .orElse(null);

        if(bophan == null){
            return "Khong tim thay!";
        }

        bophanRepository.delete(
                bophan
        );

        return "Xoa thanh cong!";
    }
}