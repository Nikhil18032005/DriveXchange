package com.cfs.DriveXchange.Services;

import com.cfs.DriveXchange.Dto.CarImageDto;
import com.cfs.DriveXchange.Repository.CarImageRepository;
import com.cfs.DriveXchange.Repository.CarRepository;
import com.cfs.DriveXchange.entity.Car;
import com.cfs.DriveXchange.entity.CarImage;
import com.cfs.DriveXchange.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarImageService {

    private final CarImageRepository carImageRepository;
    private final CarRepository carRepository;


    public CarImage addImage(CarImageDto dto) {

        Car car = carRepository.findById(dto.getCarId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Car", "id", dto.getCarId()));

        // handle primary image
        if (dto.isPrimary()) {
            carImageRepository.findByCarAndPrimaryTrue(car)
                    .ifPresent(existing -> {
                        existing.setPrimary(false);
                        carImageRepository.save(existing);
                    });
        }

        CarImage image = new CarImage();
        image.setCar(car);
        image.setImageUrl(dto.getImageUrl());
        image.setPrimary(dto.isPrimary());

        return carImageRepository.save(image);
    }


    public List<CarImage> getByCar(Long carId) {

        Car car = carRepository.findById(carId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Car", "id", carId));

        return carImageRepository.findByCar(car);
    }
}