package com.cfs.DriveXchange.Dto;

import com.cfs.DriveXchange.entity.BookingStatus;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponseDto {

    private Long bookingId;
    private Long userId;
    private Long carId;

    private LocalDateTime preferredDate;

    private BookingStatus status;
    private LocalDateTime createdAt;
}