package com.cfs.DriveXchange.controller;

import com.cfs.DriveXchange.Dto.*;
import com.cfs.DriveXchange.Services.BookingService;
import com.cfs.DriveXchange.entity.BookingStatus;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService service;

    @PostMapping
    public ResponseEntity<BookingResponseDto> createBooking(
            @Valid @RequestBody BookingRequestDto dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(dto));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BookingResponseDto>> getUserBookings(
            @PathVariable Long userId) {

        return ResponseEntity.ok(service.getByUser(userId));
    }

    @PutMapping("/{bookingId}/status")
    public ResponseEntity<BookingResponseDto> updateStatus(
            @PathVariable Long bookingId,
            @RequestParam BookingStatus status) {

        return ResponseEntity.ok(
                service.updateStatus(bookingId, status)
        );
    }
}