package com.cfs.DriveXchange.Dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewRequestDto {

    @NotNull
    private Long userId;

    private Long carId;
    private Long dealerId;

    @NotBlank
    private String comment;

    @NotNull
    @Min(1)
    @Max(5)
    private Double rating;
}