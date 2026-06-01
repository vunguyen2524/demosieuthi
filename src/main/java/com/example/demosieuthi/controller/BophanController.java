package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.BophanRequest;
import com.example.demosieuthi.dto.response.BophanResponse;
import com.example.demosieuthi.dto.response.PageResponse;
import jakarta.validation.Valid;
import com.example.demosieuthi.service.BophanService;
import org.springframework.web.bind.annotation.*;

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
    public PageResponse<BophanResponse> getAll(

            @RequestParam(defaultValue = "0")
            Integer pageNumber,

            @RequestParam(defaultValue = "10")
            Integer pageSize

    ){

        return bophanService.getAll(
                pageNumber,
                pageSize
        );
    }
    @PostMapping
    public BophanResponse save(@Valid @RequestBody BophanRequest request){
        return  bophanService.save(request);
    }

    @GetMapping("/{mabp}")
    public BophanResponse getById(@PathVariable Integer mabp){
        return  bophanService.getById(mabp);
    }

    @PutMapping("/{mabp}")
    public BophanResponse update(@PathVariable Integer mabp,@Valid @RequestBody BophanRequest request){
        return bophanService.update(mabp, request);
    }

    @DeleteMapping("/{mabp}")
    public void delete(@PathVariable  Integer mabp){
         bophanService.delete(mabp);
    }
}