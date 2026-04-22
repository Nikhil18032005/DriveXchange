package com.cfs.DriveXchange.controller;

import com.cfs.DriveXchange.Dto.UserRequestDto;
import com.cfs.DriveXchange.Dto.UserResponseDto;
import com.cfs.DriveXchange.Services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(
            @Valid @RequestBody UserRequestDto dto) {

        return new ResponseEntity<>(
                userService.create(dto),
                HttpStatus.CREATED
        );
    }


    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUser(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                userService.getById(id)
        );
    }
}
