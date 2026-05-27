package com.example.demosieuthi.service;

import com.example.demosieuthi.entity.Donhang;
import com.example.demosieuthi.entity.Khachhang;
import com.example.demosieuthi.repository.DonhangRepository;
import com.example.demosieuthi.repository.KhachhangRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonhangService {

    private final KhachhangRepository khachhangRepository;
    private final DonhangRepository donhangRepository;
     public DonhangService(
             KhachhangRepository khachhangRepository,
             DonhangRepository donhangRepository
     ){
         this.khachhangRepository = khachhangRepository;
         this.donhangRepository = donhangRepository;
     }

     public List<Donhang> getAll(){
         return donhangRepository.findAll();
     }
      public Donhang save(Donhang donhang){
         Khachhang khachhang = khachhangRepository.findById(donhang.getKhachhang().getMakh()).orElse(null);
         if(khachhang == null){
             return null;
         }
         donhang.setKhachhang(khachhang);
         return donhangRepository.save(donhang);
      }
      public Donhang getById(String sohieudh){
         return donhangRepository.findById(sohieudh).orElse(null);
      }
      public Donhang update(String sohieudh, Donhang newDonhang){
         Donhang oldDonhang = donhangRepository.findById(sohieudh).orElse(null);
         if(oldDonhang==null){
             return null;
         }
         Khachhang khachhang = khachhangRepository.findById(newDonhang.getKhachhang().getMakh()).orElse(null);
         if(khachhang == null){
             return null;
         }
         oldDonhang.setKhachhang(khachhang);
         oldDonhang.setNgaydh(newDonhang.getNgaydh());
         return donhangRepository.save(oldDonhang);
      }
      public String delete(String sohieudh){
         Donhang donhang = donhangRepository.findById(sohieudh).orElse(null);
         if(donhang==null){
             return "Khong tim thay don dat hang";
         }
         donhangRepository.delete(donhang);
         return "Xoa Thanh Cong !";
      }
}