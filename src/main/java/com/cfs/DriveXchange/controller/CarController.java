package com.cfs.DriveXchange.controller;

import com.cfs.DriveXchange.Dto.CarRequestDto;
import com.cfs.DriveXchange.Dto.CarResponseDto;
import com.cfs.DriveXchange.Services.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
public class CarController {

    private final CarService carService;

    @PostMapping
    public ResponseEntity<CarResponseDto> addCar(
            @RequestBody CarRequestDto dto) {

        return new ResponseEntity<>(
                carService.create(dto),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<CarResponseDto> getCar(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                carService.getById(id)
        );
    }
}