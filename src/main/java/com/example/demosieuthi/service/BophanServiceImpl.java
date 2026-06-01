package com.example.demosieuthi.service;

import com.example.demosieuthi.dto.request.BophanRequest;
import com.example.demosieuthi.dto.response.BophanResponse;
import com.example.demosieuthi.dto.response.PageResponse;
import com.example.demosieuthi.entity.Bophan;
import com.example.demosieuthi.exception.AppException;
import com.example.demosieuthi.exception.ErrorCode;
import com.example.demosieuthi.mapper.BophanMapper;
import com.example.demosieuthi.repository.BophanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor

public class BophanServiceImpl implements BophanService {

    private final BophanRepository bophanRepository;
    private final BophanMapper bophanMapper;

    @Override
    public PageResponse<BophanResponse> getAll(
            Integer pageNumber,
            Integer pageSize
    ) {

        Pageable pageable =
                PageRequest.of(
                        pageNumber,
                        pageSize
                );

        Page<BophanResponse> page =
                bophanRepository.findAll(pageable)
                        .map(bophanMapper::toResponse);

        return PageResponse.from(page);
    }

    @Override
    public BophanResponse save(
            BophanRequest request
    ) {

        Bophan bophan =
                new Bophan();

        bophan.setTenbp(
                request.getTenbp()
        );
        Bophan saved = bophanRepository.save(bophan);
        return bophanMapper.toResponse(saved);

    }

    @Override
    public BophanResponse getById(
            Integer mabp
    ) {
        Bophan bophan = bophanRepository.findById(mabp).orElseThrow(
                () -> new AppException(
                        ErrorCode.DEPARTMENT_NOT_FOUND
                )
        );

        return bophanMapper.toResponse(bophan);
    }

    @Override
    public BophanResponse update(
            Integer mabp,
            BophanRequest request
    ) {

        Bophan oldBophan =
                bophanRepository
                        .findById(mabp)
                        .orElseThrow(
                                () -> new AppException(
                                        ErrorCode.DEPARTMENT_NOT_FOUND
                                )
                        );


        oldBophan.setTenbp(
                request.getTenbp()
        );

        Bophan updated = bophanRepository.save(oldBophan);
        return bophanMapper.toResponse(updated);

    }

    @Override
    public void delete(
            Integer mabp
    ) {

        Bophan bophan =
                bophanRepository
                        .findById(mabp)
                        .orElseThrow(
                                () -> new AppException(
                                        ErrorCode.DEPARTMENT_NOT_FOUND
                                )
                        );
        bophanRepository.delete(bophan);
    }

}