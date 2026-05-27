package com.example.demosieuthi.service;
import com.example.demosieuthi.entity.Mathang;
import com.example.demosieuthi.entity.Bophan;
import com.example.demosieuthi.repository.BophanRepository;
import com.example.demosieuthi.repository.MathangRepository;

import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class MathangService {
   private final MathangRepository mathangRepository;
   private final BophanRepository bophanRepository;
   public MathangService(
           MathangRepository mathangRepository,
           BophanRepository bophanRepository
   ){
       this.mathangRepository=mathangRepository;
       this.bophanRepository=bophanRepository;
   }
   public List<Mathang> getAll(){
       return mathangRepository.findAll();
   }
   public Mathang save(Mathang mathang){
       Bophan bophan = bophanRepository.findById(mathang.getBophan().getMabp()).orElse(null);
       if(bophan==null){
           return null;
       }
       mathang.setBophan(bophan);
       return mathangRepository.save(mathang);
   }
   public Mathang getById(String masmh){
       return mathangRepository.findById(masmh).orElse(null);
   }
    public Mathang update(
            String masmh, Mathang newMathang
    ){

        Mathang oldMathang =
                mathangRepository.findById(masmh).orElse(null);
        if(oldMathang == null){
            return null;
        }
        Bophan bophan = bophanRepository .findById( newMathang.getBophan().getMabp()).orElse(null);
        if(bophan == null){
            return null;
        }
        oldMathang.setBophan(bophan);
        oldMathang.setTenmh(
                newMathang.getTenmh()
        );
        return mathangRepository
                .save(oldMathang);
    }
   public String delete(String masmh){
       Mathang mathang = mathangRepository.findById(masmh).orElse(null);
       if(mathang == null){
           return  ("Khong tim thay mat hang!");
       }
       mathangRepository.delete(mathang);
       return (" Xoa Thanh Cong!");
   }
}
