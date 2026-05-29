
package com.example.demosieuthi.service;
import com.example.demosieuthi.exception.AppException;
import com.example.demosieuthi.exception.ErrorCode;
import com.example.demosieuthi.dto.request.NhanvienRequest;
import com.example.demosieuthi.entity.Bophan;
import com.example.demosieuthi.entity.Nhanvien;
import com.example.demosieuthi.repository.BophanRepository;
import com.example.demosieuthi.repository.NhanvienRepository;
import com.example.demosieuthi.dto.response.NhanvienResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NhanvienService {

    private final NhanvienRepository nhanvienRepository;

    private final BophanRepository bophanRepository;


    public List<NhanvienResponse> getAll() {

        return nhanvienRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }



    public NhanvienResponse save(
            NhanvienRequest request
    ) {

        Bophan bophan =
                bophanRepository.findById(
                        request.getMabp()
                ).orElseThrow(
                        ()-> new AppException(
                                ErrorCode.DEPARTMENT_NOT_FOUND
                        )
                );


        Nhanvien nhanvien =
                new Nhanvien();

        nhanvien.setTennv(
                request.getTennv()
        );

        nhanvien.setLuong(
                request.getLuong()
        );

        nhanvien.setBophan(
                bophan
        );

        Nhanvien savedNhanvien =
                nhanvienRepository.save(
                        nhanvien
                );

        return convertToResponse(
                savedNhanvien
        );
    }



    public NhanvienResponse getById( Integer manv ){
        Nhanvien nhanvien = nhanvienRepository.findById( manv ).orElseThrow(
                () -> new AppException(
                        ErrorCode.EMPLOYEE_NOT_FOUND
                )
        );

        return convertToResponse( nhanvien );
    }

    public NhanvienResponse update(
            Integer manv,
            NhanvienRequest request
    ) {

        Nhanvien oldNhanvien =
                nhanvienRepository.findById(
                        manv
                ).orElseThrow(
                        ()-> new AppException(
                                ErrorCode.EMPLOYEE_NOT_FOUND
                        )
                );



        Bophan bophan =
                bophanRepository.findById(
                        request.getMabp()
                ).orElseThrow(
                        ()->new AppException(
                                ErrorCode.DEPARTMENT_NOT_FOUND
                        )
                );



        oldNhanvien.setTennv(
                request.getTennv()
        );

        oldNhanvien.setLuong(
                request.getLuong()
        );

        oldNhanvien.setBophan(
                bophan
        );

        Nhanvien updatedNhanvien =
                nhanvienRepository.save(
                        oldNhanvien
                );

        return convertToResponse(
                updatedNhanvien
        );
    }



    public void delete(Integer manv){

        Nhanvien nhanvien =
                nhanvienRepository.findById(manv)
                        .orElseThrow(
                                () -> new AppException(
                                        ErrorCode.EMPLOYEE_NOT_FOUND
                                )
                        );

        nhanvienRepository.delete(nhanvien);
    }
    private NhanvienResponse convertToResponse(
            Nhanvien nhanvien
    ){

        NhanvienResponse response =
                new NhanvienResponse();

        response.setManv(
                nhanvien.getManv()
        );

        response.setTennv(
                nhanvien.getTennv()
        );

        response.setLuong(
                nhanvien.getLuong()
        );

        response.setMabp(
                nhanvien.getBophan().getMabp()
        );

        response.setTenbp(
                nhanvien.getBophan().getTenbp()
        );

        return response;
    }


}

