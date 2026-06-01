package com.example.demosieuthi.service;

import com.example.demosieuthi.dto.request.NguoicungcapRequest;
import com.example.demosieuthi.dto.response.NguoicungcapResponse;
import com.example.demosieuthi.dto.response.PageResponse;
import com.example.demosieuthi.entity.Nguoicungcap;
import com.example.demosieuthi.exception.AppException;
import com.example.demosieuthi.exception.ErrorCode;
import com.example.demosieuthi.mapper.NguoicungcapMapper;
import com.example.demosieuthi.repository.NguoicungcapRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class NguoicungcapServiceImpl implements NguoicungcapService {

    private final NguoicungcapRepository nguoicungcapRepository;
    private final NguoicungcapMapper nguoicungcapMapper;

    @Override
    public PageResponse<NguoicungcapResponse> getAll(
            Integer pageNumber,
            Integer pageSize
    ) {

        Pageable pageable =
                PageRequest.of(
                        pageNumber,
                        pageSize
                );

        Page<NguoicungcapResponse> page =
                nguoicungcapRepository.findAll(pageable)
                        .map(nguoicungcapMapper::toResponse);

        return PageResponse.from(page);
    }

    @Override
    public NguoicungcapResponse save(
            NguoicungcapRequest request
    ) {

        Nguoicungcap nguoicungcap =
                new Nguoicungcap();

        nguoicungcap.setTenncc(
                request.getTenncc()
        );

        nguoicungcap.setDiachi(
                request.getDiachi()
        );

        Nguoicungcap saved =
                nguoicungcapRepository.save(
                        nguoicungcap
                );

        return nguoicungcapMapper.toResponse(
                saved
        );
    }

    @Override
    public NguoicungcapResponse getById(Integer mancc) {
        Nguoicungcap ncc = nguoicungcapRepository.findById(mancc).orElseThrow(
                () -> new AppException(
                        ErrorCode.SUPPLIER_NOT_FOUND
                )
        );

        return nguoicungcapMapper.toResponse(ncc);
    }

    @Override
    public NguoicungcapResponse update(Integer mancc, NguoicungcapRequest request) {
        Nguoicungcap oldNguoicungcap = nguoicungcapRepository.findById(mancc).orElseThrow(
                () -> new AppException(
                        ErrorCode.SUPPLIER_NOT_FOUND
                )
        );

        oldNguoicungcap.setTenncc(request.getTenncc());
        oldNguoicungcap.setDiachi(request.getDiachi());

        Nguoicungcap updated =
                nguoicungcapRepository.save(
                        oldNguoicungcap
                );

        return nguoicungcapMapper.toResponse(
                updated
        );
    }

    @Override
    public void delete(Integer mancc) {

        Nguoicungcap nguoicungcap =
                nguoicungcapRepository.findById(mancc)
                        .orElseThrow(
                                () -> new AppException(
                                        ErrorCode.SUPPLIER_NOT_FOUND
                                )
                        );

        nguoicungcapRepository.delete(nguoicungcap);
    }

}
