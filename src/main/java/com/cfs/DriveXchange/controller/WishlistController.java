package com.cfs.DriveXchange.controller;

import com.cfs.DriveXchange.Dto.WishlistDto;
import com.cfs.DriveXchange.Services.WishlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wishlist")
@RequiredArgsConstructor
public class WishlistController {

    private final WishlistService service;

    @PostMapping
    public ResponseEntity<Void> addToWishlist(
            @RequestBody WishlistDto dto) {

        service.add(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping
    public ResponseEntity<Void> removeFromWishlist(
            @RequestParam Long userId,
            @RequestParam Long carId) {

        service.remove(userId, carId);
        return ResponseEntity.noContent().build();
    }
}
