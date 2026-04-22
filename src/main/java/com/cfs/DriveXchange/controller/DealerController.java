package com.cfs.DriveXchange.controller;

import com.cfs.DriveXchange.Dto.DealerDto;
import com.cfs.DriveXchange.Services.DealerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dealers")
@RequiredArgsConstructor
public class DealerController {

    private final DealerService service;

    @PostMapping
    public ResponseEntity<DealerDto> createDealer(
            @RequestBody DealerDto dto) {

        return new ResponseEntity<>(
                service.create(dto),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<DealerDto> getDealer(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.getById(id));
    }
}

