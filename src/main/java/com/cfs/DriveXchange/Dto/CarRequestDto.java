package com.cfs.DriveXchange.Dto;

import com.cfs.DriveXchange.entity.Car;
import lombok.Data;

@Data
public class CarRequestDto {

    private String brand;
    private String model;
    private String variant;
    private Integer year;
    private String registrationState;
    private Integer kmDriven;

    private Car.FuelType fuelType;
    private Car.Transmission transmission;
    private Car.Ownership ownership;

    private Double price;
    private String description;

    private Long sellerId;
}