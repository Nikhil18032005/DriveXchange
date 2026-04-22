package com.cfs.DriveXchange.Services;

import com.cfs.DriveXchange.Dto.CarRequestDto;
import com.cfs.DriveXchange.Dto.CarResponseDto;
import com.cfs.DriveXchange.Repository.CarRepository;
import com.cfs.DriveXchange.Repository.UserRepository;
import com.cfs.DriveXchange.entity.Car;
import com.cfs.DriveXchange.entity.User;
import com.cfs.DriveXchange.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CarService {

    private final CarRepository carRepository;
    private final UserRepository userRepository;


    public CarResponseDto create(CarRequestDto dto) {

        User seller = userRepository.findById(dto.getSellerId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User", "id", dto.getSellerId()));

        Car car = Car.builder()
                .brand(dto.getBrand())
                .model(dto.getModel())
                .variant(dto.getVariant())
                .year(dto.getYear())
                .registrationState(dto.getRegistrationState())
                .kmDriven(dto.getKmDriven())
                .fuelType(dto.getFuelType())
                .transmission(dto.getTransmission())
                .ownership(dto.getOwnership())
                .price(dto.getPrice())
                .description(dto.getDescription())
                .seller(seller)
                .build();

        Car saved = carRepository.save(car);

        return mapToDto(saved);
    }


    public CarResponseDto getById(Long id) {

        Car car = carRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Car", "id", id));

        return mapToDto(car);
    }


    private CarResponseDto mapToDto(Car car) {

        CarResponseDto dto = new CarResponseDto();

        dto.setId(car.getId());
        dto.setBrand(car.getBrand());
        dto.setModel(car.getModel());
        dto.setVariant(car.getVariant());
        dto.setYear(car.getYear());
        dto.setRegistrationState(car.getRegistrationState());
        dto.setKmDriven(car.getKmDriven());
        dto.setFuelType(car.getFuelType());
        dto.setTransmission(car.getTransmission());
        dto.setOwnership(car.getOwnership());
        dto.setPrice(car.getPrice());
        dto.setDescription(car.getDescription());

        dto.setSellerId(car.getSeller().getId());
        dto.setStatus(car.getStatus());
        dto.setCreatedAt(car.getCreatedAt());

        return dto;
    }
}