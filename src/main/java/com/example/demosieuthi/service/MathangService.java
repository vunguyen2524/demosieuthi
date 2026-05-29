package com.example.demosieuthi.service;
import com.example.demosieuthi.dto.response.MathangResponse;
import com.example.demosieuthi.dto.request.MathangRequest;
import com.example.demosieuthi.entity.Bophan;
import com.example.demosieuthi.entity.Mathang;
import com.example.demosieuthi.repository.BophanRepository;
import com.example.demosieuthi.repository.MathangRepository;
import com.example.demosieuthi.exception.AppException;
import com.example.demosieuthi.exception.ErrorCode;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MathangService{
    private final MathangRepository mathangRepository;
    private final BophanRepository bophanRepository;

    public List<MathangResponse> getAll(){
        return mathangRepository.findAll().stream().map(this::convertToResponse).toList();

}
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
        return convertToResponse(saved);

}
public MathangResponse getById( Integer masmh){
        Mathang mathang = mathangRepository.findById(masmh).orElseThrow(
                ()-> new AppException(
                        ErrorCode.PRODUCT_NOT_FOUND
                )
        );
        return convertToResponse(mathang);
}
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
        return convertToResponse(updated);
}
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

    private MathangResponse convertToResponse(
            Mathang mathang
    ){
        MathangResponse response = new MathangResponse();
        response.setMasmh(mathang.getMasmh());
        response.setTenmh(mathang.getTenmh());
        response.setMabp(mathang.getBophan().getMabp());
        response.setTenbp(mathang.getBophan().getTenbp());
        return response;
    }
}