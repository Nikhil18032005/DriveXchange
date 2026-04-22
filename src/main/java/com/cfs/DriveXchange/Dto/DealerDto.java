package com.cfs.DriveXchange.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DealerDto {

    private Long dealerId;

    private String dealerName;
    private String address;
    private String email;
    private String phone;
    private Double rating;
}