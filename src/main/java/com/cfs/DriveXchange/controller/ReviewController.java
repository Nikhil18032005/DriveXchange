package com.cfs.DriveXchange.controller;


import com.cfs.DriveXchange.Dto.ReviewRequestDto;
import com.cfs.DriveXchange.Services.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    private ReviewService service;

    @PostMapping
    public ResponseEntity<Void> addReview(
            @RequestBody ReviewRequestDto dto) {

        service.addReview(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/car/{carId}")
    public ResponseEntity<?> getCarReviews(
            @PathVariable Long carId) {

        return ResponseEntity.ok(service.getReviewsByCar(carId));
    }

    @GetMapping("/dealer/{dealerId}")
    public ResponseEntity<?> getDealerReviews(
            @PathVariable Long dealerId) {

        return ResponseEntity.ok(service.getReviewsByDealer(dealerId));
    }
}
