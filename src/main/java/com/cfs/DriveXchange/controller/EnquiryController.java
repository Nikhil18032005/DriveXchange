package com.cfs.DriveXchange.controller;

import com.cfs.DriveXchange.Dto.EnquiryDto;
import com.cfs.DriveXchange.Services.EnquiryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enquiries")
@RequiredArgsConstructor
public class EnquiryController {

    private final EnquiryService service;

    @PostMapping
    public ResponseEntity<EnquiryDto> createEnquiry(
            @RequestBody EnquiryDto dto) {

        EnquiryDto response = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<EnquiryDto>> getUserEnquiries(
            @PathVariable Long userId) {

        return ResponseEntity.ok(service.getByUser(userId));
    }
}