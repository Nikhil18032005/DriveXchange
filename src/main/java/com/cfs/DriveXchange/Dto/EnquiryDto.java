package com.cfs.DriveXchange.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnquiryDto {

    private Long userId;
    private Long carId;
    private Long sellerId;
    private String message;
}
