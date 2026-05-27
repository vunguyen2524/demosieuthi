package com.example.demosieuthi.controller;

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
    public Bophan save(@Valid @RequestBody Bophan bophan){
        return  bophanService.save(bophan);
    }
    @GetMapping("/{mabp}")
    public Bophan getById(@PathVariable String mabp){
        return  bophanService.getById(mabp);
    }
    @PutMapping("/{mabp}")
    public Bophan update(@PathVariable String mabp,@Valid @RequestBody Bophan bophan){
        return bophanService.update(mabp,bophan);
    }
    @DeleteMapping("/{mabp}")
    public String delete(@PathVariable  String mabp){
        return bophanService.delete(mabp);
    }
}