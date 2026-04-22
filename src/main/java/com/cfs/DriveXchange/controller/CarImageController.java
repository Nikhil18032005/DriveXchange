package com.cfs.DriveXchange.controller;

import com.cfs.DriveXchange.Dto.CarImageDto;
import com.cfs.DriveXchange.Services.CarImageService;
import com.cfs.DriveXchange.entity.CarImage;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/car-images")
@RequiredArgsConstructor
public class CarImageController {

    private final CarImageService carImageService;

    @PostMapping
    public ResponseEntity<CarImage> uploadImage(
            @RequestBody CarImageDto dto) {

        return new ResponseEntity<>(
                carImageService.addImage(dto),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/car/{carId}")
    public ResponseEntity<List<CarImage>> getImages(
            @PathVariable Long carId) {

        return ResponseEntity.ok(
                carImageService.getByCar(carId)
        );
    }
}