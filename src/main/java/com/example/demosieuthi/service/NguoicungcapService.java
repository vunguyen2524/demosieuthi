package com.example.demosieuthi.service;
import com.example.demosieuthi.dto.request.NguoicungcapRequest;
import com.example.demosieuthi.dto.response.NguoicungcapResponse;
import com.example.demosieuthi.entity.Nguoicungcap;
import com.example.demosieuthi.repository.NguoicungcapRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.demosieuthi.exception.AppException;
import com.example.demosieuthi.exception.ErrorCode;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NguoicungcapService {

   private final NguoicungcapRepository nguoicungcapRepository;

    public List<NguoicungcapResponse> getAll(){
        return nguoicungcapRepository.findAll()
                .stream()
                .map(
                        this::convertToResponse
                ).toList();
    }
    public NguoicungcapResponse save(
            NguoicungcapRequest request
    ){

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

        return convertToResponse(
                saved
        );
    }
    public NguoicungcapResponse getById(Integer mancc){
        Nguoicungcap ncc= nguoicungcapRepository.findById(mancc).orElseThrow(
                ()-> new AppException(
                        ErrorCode.SUPPLIER_NOT_FOUND
                )
        );

        return  convertToResponse(ncc);
    }
    public NguoicungcapResponse update(Integer mancc, NguoicungcapRequest request){
        Nguoicungcap oldNguoicungcap = nguoicungcapRepository.findById(mancc).orElseThrow(
                ()-> new AppException(
                        ErrorCode.SUPPLIER_NOT_FOUND
                )
        );

        oldNguoicungcap.setTenncc(request.getTenncc());
        oldNguoicungcap.setDiachi(request.getDiachi());

        Nguoicungcap updated =
                nguoicungcapRepository.save(
                        oldNguoicungcap
                );

        return convertToResponse(
                updated
        );
    }
    public void delete(Integer mancc){

        Nguoicungcap nguoicungcap =
                nguoicungcapRepository.findById(mancc)
                        .orElseThrow(
                                () -> new AppException(
                                        ErrorCode.SUPPLIER_NOT_FOUND
                                )
                        );

        nguoicungcapRepository.delete(nguoicungcap);
    }
    private NguoicungcapResponse convertToResponse(
            Nguoicungcap nguoicungcap
    ){
        NguoicungcapResponse response = new NguoicungcapResponse();
        response.setMancc(nguoicungcap.getMancc());
        response.setTenncc(nguoicungcap.getTenncc());
        response.setDiachi(nguoicungcap.getDiachi());
        return response;
    }
}
