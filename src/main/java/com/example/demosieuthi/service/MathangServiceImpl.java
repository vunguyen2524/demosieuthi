package com.example.demosieuthi.service;
import com.example.demosieuthi.dto.response.MathangResponse;
import com.example.demosieuthi.dto.response.PageResponse;
import com.example.demosieuthi.dto.request.MathangRequest;
import com.example.demosieuthi.entity.Bophan;
import com.example.demosieuthi.entity.Mathang;
import com.example.demosieuthi.repository.BophanRepository;
import com.example.demosieuthi.repository.MathangRepository;
import com.example.demosieuthi.exception.AppException;
import com.example.demosieuthi.exception.ErrorCode;
import com.example.demosieuthi.mapper.MathangMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MathangServiceImpl implements MathangService{
    private final MathangRepository mathangRepository;
    private final BophanRepository bophanRepository;
    private final MathangMapper mathangMapper;

    @Override
    public PageResponse<MathangResponse> getAll(
            Integer pageNumber,
            Integer pageSize
    ) {

        Pageable pageable =
                PageRequest.of(
                        pageNumber,
                        pageSize
                );

        Page<MathangResponse> page =
                mathangRepository.findAll(pageable)
                        .map(mathangMapper::toResponse);

        return PageResponse.from(page);
    }

    @Override
    public MathangResponse save(MathangRequest request){
        Bophan bophan = bophanRepository.findById(request.getMabp()).orElseThrow(
                ()-> new AppException(
                        ErrorCode.DEPARTMENT_NOT_FOUND
                )
        );
        Mathang mathang = new Mathang();
        mathang.setTenmh(request.getTenmh());
        mathang.setBophan(bophan);
        Mathang saved = mathangRepository.save(mathang);
        return mathangMapper.toResponse(saved);

    }

    @Override
    public MathangResponse getById( Integer masmh){
        Mathang mathang = mathangRepository.findById(masmh).orElseThrow(
                ()-> new AppException(
                        ErrorCode.PRODUCT_NOT_FOUND
                )
        );
        return mathangMapper.toResponse(mathang);
    }

    @Override
    public MathangResponse update(
            Integer masmh, MathangRequest request
    ){
        Mathang oldMathang = mathangRepository.findById(masmh).orElseThrow(
                () -> new AppException(
                        ErrorCode.PRODUCT_NOT_FOUND
                )
        );

        Bophan bophan = bophanRepository.findById(request.getMabp()).orElseThrow(
                () -> new AppException(
                        ErrorCode.DEPARTMENT_NOT_FOUND
                )
        );

        oldMathang.setTenmh(request.getTenmh());
        oldMathang.setBophan(bophan);
        Mathang updated = mathangRepository.save(oldMathang);
        return mathangMapper.toResponse(updated);
    }

    @Override
    public void delete(
            Integer masmh
    ) {

        Mathang mathang =
                mathangRepository.findById(masmh).orElseThrow(
                        ()-> new AppException(
                                ErrorCode.PRODUCT_NOT_FOUND
                        )
                );

        mathangRepository.delete(
                mathang
        );
    }


}