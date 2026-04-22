package com.cfs.DriveXchange.Dto;

import java.time.LocalDateTime;

public class ReviewResponseDto {

    private Long reviewId;
    private Long userId;
    private Long carId;
    private Long dealerId;

    private String comment;
    private Double rating;

    private LocalDateTime createdAt;
}
