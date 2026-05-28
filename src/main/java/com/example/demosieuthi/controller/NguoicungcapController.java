package com.example.demosieuthi.controller;
import com.example.demosieuthi.dto.request.NguoicungcapRequest;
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
    public Nguoicungcap save(@Valid @RequestBody NguoicungcapRequest request){
        return nguoicungcapService.save(request);
    }

    @GetMapping("/{mancc}")
    public Nguoicungcap getById(@PathVariable  Integer mancc){
        return nguoicungcapService.getById(mancc);
    }

    @PutMapping("/{mancc}")
    public Nguoicungcap update(@PathVariable Integer mancc,@Valid @RequestBody NguoicungcapRequest request){
        return nguoicungcapService.update(mancc, request);
    }

    @DeleteMapping("/{mancc}")
    public String delete(@PathVariable  Integer mancc){
        return nguoicungcapService.delete(mancc);
    }
}