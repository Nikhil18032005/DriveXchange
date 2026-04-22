package com.cfs.DriveXchange.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarSpecificationDto {

    private Long carId;
    private String engineCc;
    private double milage;
    private String torque;
    private String power;
    private int seatCapacity;
    private String bodyType;
}
