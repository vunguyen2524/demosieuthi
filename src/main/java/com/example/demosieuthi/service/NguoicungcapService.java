package com.example.demosieuthi.service;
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
    public Nguoicungcap save(Nguoicungcap nguoicungcap){
        return nguoicungcapRepository.save(nguoicungcap);
    }
    public Nguoicungcap getById(String mancc){
        return nguoicungcapRepository.findById(mancc).orElse(null);
    }
    public Nguoicungcap update(String mancc, Nguoicungcap newNguoicungcap){
        Nguoicungcap oldNguoicungcap = nguoicungcapRepository.findById(mancc).orElse(null);
        if(oldNguoicungcap == null){
            return null;
        }
        oldNguoicungcap.setTenncc(newNguoicungcap.getTenncc());
        oldNguoicungcap.setDiachi(newNguoicungcap.getDiachi());

        return nguoicungcapRepository.save(oldNguoicungcap);
    }
    public String delete(String mancc){
        Nguoicungcap nguoicungcap = nguoicungcapRepository.findById(mancc).orElse(null);
        if(nguoicungcap==null){
            return ("Khong tim thay!");
        }
        nguoicungcapRepository.delete(nguoicungcap);
        return ("Xoa Thanh Cong!");
    }
}
