package com.example.demosieuthi.controller;
import com.example.demosieuthi.entity.Nguoicungcap;
import com.example.demosieuthi.entity.Nhanvien;
import com.example.demosieuthi.service.NguoicungcapService;
import com.example.demosieuthi.service.NhanvienService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/nguoicungcap")

public class NguoicungcapController {
    private final NguoicungcapService nguoicungcapService;
    public NguoicungcapController(
            NguoicungcapService nguoicungcapService
    ){
        this.nguoicungcapService = nguoicungcapService;
    }

    @GetMapping
    public List<Nguoicungcap> getAll(){
        return  nguoicungcapService.getAll();
    }

    @PostMapping
    public Nguoicungcap save(@Valid @RequestBody Nguoicungcap nguoicungcap){
        return nguoicungcapService.save(nguoicungcap);
    }

    @GetMapping("/{mancc}")
    public Nguoicungcap getById(@PathVariable  String mancc){
        return nguoicungcapService.getById(mancc);
    }

    @PutMapping("/{mancc}")
    public Nguoicungcap update(@PathVariable String mancc,@Valid @RequestBody Nguoicungcap nguoicungcap){
        return nguoicungcapService.update(mancc, nguoicungcap);
    }

    @DeleteMapping("/{mancc}")
    public String delete(@PathVariable  String mancc){
        return nguoicungcapService.delete(mancc);
    }
}