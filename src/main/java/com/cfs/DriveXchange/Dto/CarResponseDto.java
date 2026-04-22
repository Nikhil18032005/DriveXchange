package com.cfs.DriveXchange.Dto;

import com.cfs.DriveXchange.entity.Car;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CarResponseDto {

    private Long id;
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
    private Car.Status status;

    private LocalDateTime createdAt;
}