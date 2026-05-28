
package com.example.demosieuthi.service;

import com.example.demosieuthi.dto.request.NhanvienRequest;
import com.example.demosieuthi.entity.Bophan;
import com.example.demosieuthi.entity.Nhanvien;
import com.example.demosieuthi.repository.BophanRepository;
import com.example.demosieuthi.repository.NhanvienRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NhanvienService {

    private final NhanvienRepository nhanvienRepository;

    private final BophanRepository bophanRepository;

    public List<Nhanvien> getAll() {
        return nhanvienRepository.findAll();
    }

    public Nhanvien save(
            NhanvienRequest request
    ) {

        Bophan bophan =
                bophanRepository.findById(
                        request.getMabp()
                ).orElse(null);

        if (bophan == null) {
            return null;
        }

        Nhanvien nhanvien =
                new Nhanvien();


        nhanvien.setTennv(
                request.getTennv()
        );

        nhanvien.setLuong(
                request.getLuong()
        );

        nhanvien.setBophan(
                bophan
        );

        return nhanvienRepository.save(
                nhanvien
        );
    }

    public Nhanvien getById(
            Integer manv
    ) {
        return nhanvienRepository.findById(
                manv
        ).orElse(null);
    }

    public Nhanvien update(
            Integer manv,
            NhanvienRequest request
    ) {

        Nhanvien oldNhanvien =
                nhanvienRepository.findById(
                        manv
                ).orElse(null);

        if (oldNhanvien == null) {
            return null;
        }

        Bophan bophan =
                bophanRepository.findById(
                        request.getMabp()
                ).orElse(null);

        if (bophan == null) {
            return null;
        }

        oldNhanvien.setTennv(
                request.getTennv()
        );

        oldNhanvien.setLuong(
                request.getLuong()
        );

        oldNhanvien.setBophan(
                bophan
        );

        return nhanvienRepository.save(
                oldNhanvien
        );
    }

    public String delete(
            Integer manv
    ) {

        Nhanvien nhanvien =
                nhanvienRepository.findById(
                        manv
                ).orElse(null);

        if (nhanvien == null) {
            return "Khong tim thay!";
        }

        nhanvienRepository.delete(
                nhanvien
        );

        return "Xoa Thanh Cong!";
    }
}

