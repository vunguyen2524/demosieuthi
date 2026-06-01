package com.example.demosieuthi.service;
import com.example.demosieuthi.dto.response.PageResponse;
import com.example.demosieuthi.exception.AppException;
import com.example.demosieuthi.exception.ErrorCode;
import com.example.demosieuthi.dto.request.NhanvienRequest;
import com.example.demosieuthi.entity.Bophan;
import com.example.demosieuthi.entity.Nhanvien;
import com.example.demosieuthi.repository.BophanRepository;
import com.example.demosieuthi.repository.NhanvienRepository;
import com.example.demosieuthi.dto.response.NhanvienResponse;
import com.example.demosieuthi.mapper.NhanvienMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
public class NhanvienServiceImpl
        implements NhanvienService  {
    private final NhanvienRepository nhanvienRepository;
    private final BophanRepository bophanRepository;
    private final NhanvienMapper nhanvienMapper;

    @Override
    public PageResponse<NhanvienResponse> getAll(
            Integer pageNumber,
            Integer pageSize
    ) {

        Pageable pageable =
                PageRequest.of(
                        pageNumber,
                        pageSize
                );

        Page<NhanvienResponse> page =
                nhanvienRepository.findAll(pageable)
                        .map(nhanvienMapper::toResponse);

        return PageResponse.from(page);
    }

    @Override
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


        return nhanvienMapper.toResponse(
                savedNhanvien
        );
    }

    @Override
    public NhanvienResponse getById( Integer manv ){
        Nhanvien nhanvien = nhanvienRepository.findById( manv ).orElseThrow(
                () -> new AppException(
                        ErrorCode.EMPLOYEE_NOT_FOUND
                )
        );
        return nhanvienMapper.toResponse( nhanvien );
    }

    @Override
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
        return nhanvienMapper.toResponse(
                updatedNhanvien
        );
    }

    @Override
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
}



