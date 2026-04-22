package com.cfs.DriveXchange.Dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequestDto {

    @NotNull
    private Long userId;

    @NotNull
    private Long carId;

    @NotNull
    @Future(message = "Preferred date must be in the future")
    private LocalDateTime preferredDate;
}