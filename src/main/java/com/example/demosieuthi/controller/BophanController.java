package com.example.demosieuthi.controller;

import com.example.demosieuthi.dto.request.BophanRequest;
import com.example.demosieuthi.dto.response.BophanResponse;
import com.example.demosieuthi.dto.response.PageResponse;
import com.example.demosieuthi.service.BophanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/bophan")
public class BophanController {
    private final BophanService bophanService;


    @GetMapping
    public ResponseEntity
            <PageResponse<BophanResponse>
                    > getAll(

            @RequestParam(defaultValue = "0")
            Integer pageNumber,

            @RequestParam(defaultValue = "10")
            Integer pageSize

    ) {

        return
                ResponseEntity.ok(
                        bophanService.getAll(
                                pageNumber,
                                pageSize
                        )
                );
    }

    @PostMapping
    public ResponseEntity<BophanResponse> save(@Valid @RequestBody BophanRequest request) {
        BophanResponse response = bophanService.save(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{mabp}")
    public ResponseEntity<BophanResponse> getById(@PathVariable Integer mabp) {
        return
                ResponseEntity.ok(
                        bophanService.getById(mabp)
                );
    }

    @PutMapping("/{mabp}")
    public ResponseEntity<BophanResponse>
    update(@PathVariable Integer mabp, @Valid @RequestBody BophanRequest request) {
        return
                ResponseEntity.ok(
                        bophanService.update(mabp, request)
                );
    }

    @DeleteMapping("/{mabp}")
    public ResponseEntity<Void> delete(@PathVariable Integer mabp) {

        bophanService.delete(mabp);
        return ResponseEntity
                .noContent()
                .build();
    }
}