package com.example.demosieuthi.service;
import com.example.demosieuthi.dto.request.NguoicungcapRequest;
import com.example.demosieuthi.entity.Nguoicungcap;
import com.example.demosieuthi.repository.NguoicungcapRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class NguoicungcapService {

   private final NguoicungcapRepository nguoicungcapRepository;
    public NguoicungcapService(NguoicungcapRepository nguoicungcapRepository){
        this.nguoicungcapRepository = nguoicungcapRepository;
    }
    public List<Nguoicungcap> getAll(){
        return nguoicungcapRepository.findAll();
    }
    public Nguoicungcap save(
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

        return nguoicungcapRepository.save(
                nguoicungcap
        );
    }
    public Nguoicungcap getById(Integer mancc){
        return nguoicungcapRepository.findById(mancc).orElse(null);
    }
    public Nguoicungcap update(Integer mancc, NguoicungcapRequest request){
        Nguoicungcap oldNguoicungcap = nguoicungcapRepository.findById(mancc).orElse(null);
        if(oldNguoicungcap == null){
            return null;
        }
        oldNguoicungcap.setTenncc(request.getTenncc());
        oldNguoicungcap.setDiachi(request.getDiachi());

        return nguoicungcapRepository.save(oldNguoicungcap);
    }
    public String delete(Integer mancc){
        Nguoicungcap nguoicungcap = nguoicungcapRepository.findById(mancc).orElse(null);
        if(nguoicungcap==null){
            return ("Khong tim thay!");
        }
        nguoicungcapRepository.delete(nguoicungcap);
        return ("Xoa Thanh Cong!");
    }
}
