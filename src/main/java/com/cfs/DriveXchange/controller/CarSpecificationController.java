package com.cfs.DriveXchange.controller;

import com.cfs.DriveXchange.Dto.CarSpecificationDto;
import com.cfs.DriveXchange.Services.CarSpecificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/car-specs")
@RequiredArgsConstructor
public class CarSpecificationController {

    private final CarSpecificationService service;

    @PostMapping
    public ResponseEntity<Void> addSpecification(
            @RequestBody CarSpecificationDto dto)
    {
        service.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

}
