package com.example.demosieuthi.service;
import com.example.demosieuthi.entity.Nhanvien;
import com.example.demosieuthi.entity.Bophan;
import com.example.demosieuthi.repository.NhanvienRepository;
import com.example.demosieuthi.repository.BophanRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service

public class NhanvienService {
    private final NhanvienRepository nhanvienRepository;
    private final BophanRepository bophanRepository;
    public NhanvienService(
            NhanvienRepository nhanvienRepository,
            BophanRepository bophanRepository
    ){
        this.nhanvienRepository = nhanvienRepository;
        this.bophanRepository = bophanRepository;
    }
    public List<Nhanvien> getAll(){
        return nhanvienRepository.findAll();
    }
    public Nhanvien save(Nhanvien nhanvien){
        Bophan bophan = bophanRepository.findById(nhanvien.getBophan().getMabp()).orElse(null);
        if(bophan==null){
            return null;
        }
        nhanvien.setBophan(bophan);
        return nhanvienRepository.save(nhanvien);
    }
    public Nhanvien getById(String manv){
        return  nhanvienRepository.findById(manv).orElse(null);
    }
    public Nhanvien update(String manv, Nhanvien newNhanvien){
        Nhanvien oldNhanvien = nhanvienRepository.findById(manv).orElse(null);
        if(oldNhanvien == null){
            return null;
        }
        Bophan bophan = bophanRepository.findById(newNhanvien.getBophan().getMabp()).orElse(null);
        if(bophan == null){
            return null;
        }
        oldNhanvien.setBophan(bophan);
        oldNhanvien.setLuong(newNhanvien.getLuong());
        oldNhanvien.setTennv(newNhanvien.getTennv());
        return nhanvienRepository.save(oldNhanvien);
    }
    public String delete(String manv){
        Nhanvien nhanvien = nhanvienRepository.findById(manv).orElse(null);
        if(nhanvien == null ){
            return ("Khong tim thay!");
        }
        nhanvienRepository.delete(nhanvien);
        return ("Xoa Thanh Cong!");
    }
}
