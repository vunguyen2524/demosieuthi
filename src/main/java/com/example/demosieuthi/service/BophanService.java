package com.example.demosieuthi.service;

import com.example.demosieuthi.dto.request.BophanRequest;
import com.example.demosieuthi.dto.response.BophanResponse;
import com.example.demosieuthi.entity.Bophan;

import com.example.demosieuthi.repository.BophanRepository;
import com.example.demosieuthi.exception.AppException;
import com.example.demosieuthi.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BophanService {

    private final BophanRepository bophanRepository;


    public List<BophanResponse> getAll(){

        return bophanRepository.findAll().stream().map(this::convertToResponse).toList();
    }

    public BophanResponse save(
            BophanRequest request
    ){

        Bophan bophan =
                new Bophan();

        bophan.setTenbp(
                request.getTenbp()
        );
        Bophan saved = bophanRepository.save(bophan);
        return convertToResponse(saved);

    }

    public BophanResponse getById(
            Integer mabp
    ){
        Bophan bophan = bophanRepository.findById(mabp).orElseThrow(
                ()-> new AppException(
                        ErrorCode.DEPARTMENT_NOT_FOUND
                )
        );

        return convertToResponse(bophan);
    }

    public BophanResponse update(
            Integer mabp,
            BophanRequest request
    ){

        Bophan oldBophan =
                bophanRepository
                        .findById(mabp)
                        .orElseThrow(
                                ()-> new AppException(
                                        ErrorCode.DEPARTMENT_NOT_FOUND
                                )
                        );



        oldBophan.setTenbp(
                request.getTenbp()
        );

        Bophan updated = bophanRepository.save(oldBophan);
        return convertToResponse(updated);

    }

    public void delete(
            Integer mabp
    ){

        Bophan bophan =
                bophanRepository
                        .findById(mabp)
                        .orElseThrow(
                                ()-> new AppException(
                                        ErrorCode.DEPARTMENT_NOT_FOUND
                                )
                        );
        bophanRepository.delete(bophan);
    }
    private BophanResponse convertToResponse (Bophan bophan){
        BophanResponse response = new BophanResponse();
        response.setTenbp(bophan.getTenbp());
        response.setMabp(bophan.getMabp());
        return response;
    }
}