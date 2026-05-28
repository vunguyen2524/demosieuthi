package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.BophanRequest;
import jakarta.validation.Valid;
import com.example.demosieuthi.entity.Bophan;
import com.example.demosieuthi.service.BophanService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/bophan")
public class BophanController {
    private final BophanService bophanService;
    public BophanController(
            BophanService bophanService
    ){
        this.bophanService = bophanService;
    }
    @GetMapping
    public List<Bophan> getAll(){
        return bophanService.getAll();
    }
    @PostMapping
    public Bophan save(@Valid @RequestBody BophanRequest request){
        return  bophanService.save(request);
    }
    @GetMapping("/{mabp}")
    public Bophan getById(@PathVariable Integer mabp){
        return  bophanService.getById(mabp);
    }
    @PutMapping("/{mabp}")
    public Bophan update(@PathVariable Integer mabp,@Valid @RequestBody BophanRequest request){
        return bophanService.update(mabp, request);
    }
    @DeleteMapping("/{mabp}")
    public String delete(@PathVariable  Integer mabp){
        return bophanService.delete(mabp);
    }
}