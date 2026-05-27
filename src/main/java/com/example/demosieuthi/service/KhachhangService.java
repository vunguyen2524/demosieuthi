package com.example.demosieuthi.service;
import com.example.demosieuthi.entity.Khachhang;
import com.example.demosieuthi.repository.KhachhangRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class KhachhangService {
  private final KhachhangRepository khachhangRepository;
  public KhachhangService(KhachhangRepository khachhangRepository ){
      this.khachhangRepository = khachhangRepository;
  }
  public List<Khachhang> getAll(){
      return khachhangRepository.findAll();
  }
  public Khachhang save(Khachhang khachhang){
      return khachhangRepository.save(khachhang);
  }
  public Khachhang update(String makh, Khachhang newKhachhang){
      Khachhang oldKhachhang = khachhangRepository.findById(makh).orElse(null);
      if(oldKhachhang==null){
          return null;
      }
      oldKhachhang.setDiachi(newKhachhang.getDiachi());
      oldKhachhang.setTenkh(newKhachhang.getTenkh());
      return khachhangRepository.save(oldKhachhang);

  }
  public Khachhang getById(String makh){
        return khachhangRepository.findById(makh).orElse(null);
    }
    public String delete(String makh){
        Khachhang khachhang = khachhangRepository.findById(makh).orElse(null);
        if(khachhang == null){
            return ("Khong Xoa duoc");
        }
        khachhangRepository.delete(khachhang);
        return ("Xoa Thanh Cong");
    }
}
