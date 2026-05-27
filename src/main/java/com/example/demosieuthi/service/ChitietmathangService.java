package com.example.demosieuthi.service;

import com.example.demosieuthi.entity.Chitietmathang;
import com.example.demosieuthi.entity.Mathang;
import com.example.demosieuthi.entity.Nguoicungcap;
import com.example.demosieuthi.repository.ChitietmathangRepository;
import com.example.demosieuthi.repository.MathangRepository;
import com.example.demosieuthi.repository.NguoicungcapRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChitietmathangService {
    private final ChitietmathangRepository chitietmathangRepository;
    private final MathangRepository mathangRepository;
    private final NguoicungcapRepository nguoicungcapRepository;
    public  ChitietmathangService(
            ChitietmathangRepository chitietmathangRepository,
            MathangRepository mathangRepository,
            NguoicungcapRepository nguoicungcapRepository
    ){
        this.chitietmathangRepository = chitietmathangRepository;
        this.nguoicungcapRepository = nguoicungcapRepository;
        this.mathangRepository = mathangRepository;
    }
    public List<Chitietmathang> getAll(){
        return chitietmathangRepository.findAll();
    }
    public Chitietmathang save(Chitietmathang chitietmathang){
        Nguoicungcap nguoicungcap = nguoicungcapRepository.findById(chitietmathang.getNguoicungcap().getMancc()).orElse(null);
        if(nguoicungcap==null){
            return null;
        }
        Mathang mathang = mathangRepository.findById(chitietmathang.getMathang().getMasmh()).orElse(null);
        if(mathang==null){
            return null;
        }
        chitietmathang.setNguoicungcap(nguoicungcap);
        chitietmathang.setMathang(mathang);
        return chitietmathangRepository.save(chitietmathang);
    }
    public Chitietmathang getById(Long id){
        return  chitietmathangRepository.findById(id).orElse(null);
    }
    public Chitietmathang update(Long id,Chitietmathang newchitietmathang){
        Chitietmathang oldChitietmathang = chitietmathangRepository.findById(id).orElse(null);
        if(oldChitietmathang==null){
            return null;
        }
        Nguoicungcap nguoicungcap = nguoicungcapRepository.findById(newchitietmathang.getNguoicungcap().getMancc()).orElse(null);
        if(nguoicungcap == null ){
            return null;
        }
        Mathang mathang =  mathangRepository.findById(newchitietmathang.getMathang().getMasmh()).orElse(null);
        if(mathang == null){
            return null;
        }
        oldChitietmathang.setMathang(mathang);
        oldChitietmathang.setNguoicungcap(nguoicungcap);
        oldChitietmathang.setGia(newchitietmathang.getGia());
        return chitietmathangRepository.save(oldChitietmathang);
    }
    public String delete(Long id){
        Chitietmathang chitietmathang = chitietmathangRepository.findById(id).orElse(null);
        if(chitietmathang ==  null){
            return ("Khong tim thay!");
        }
        chitietmathangRepository.delete(chitietmathang);
        return ("Xoa thanh cong!");
    }

}
