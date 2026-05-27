package com.example.demosieuthi.service;

import com.example.demosieuthi.entity.Bophan;
import com.example.demosieuthi.repository.BophanRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class  BophanService {

    private final BophanRepository bophanRepository;

    public BophanService(BophanRepository bophanRepository) {
        this.bophanRepository = bophanRepository;
    }

    public List<Bophan> getAll() {
        return bophanRepository.findAll();
    }


    public Bophan save(Bophan bophan) {
        return bophanRepository.save(bophan);
    }


    public Bophan getById(String mabp) {
        return bophanRepository.findById(mabp).orElse(null);
    }


    public String delete(String mabp) {

        Bophan bophan = bophanRepository.findById(mabp)
                .orElse(null);

        if (bophan == null) {
            return "Không tìm thấy phòng ban";
        }

        bophanRepository.delete(bophan);

        return "Xóa phòng ban thành công";
    }


    public Bophan update(String mabp, Bophan newBophan) {

        Bophan oldBophan = bophanRepository.findById(mabp)
                .orElse(null);

        if (oldBophan == null) {
            return null;
        }

        oldBophan.setTenbp(newBophan.getTenbp());

        return bophanRepository.save(oldBophan);
    }
}