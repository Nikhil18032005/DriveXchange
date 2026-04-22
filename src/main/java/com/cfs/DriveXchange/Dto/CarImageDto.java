package com.cfs.DriveXchange.Dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarImageDto {

    private Long carId;
    private String imageUrl;
    private boolean primary;
}