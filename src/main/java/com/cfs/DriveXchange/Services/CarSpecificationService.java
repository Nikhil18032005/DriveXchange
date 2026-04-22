package com.cfs.DriveXchange.Services;

import com.cfs.DriveXchange.Dto.CarSpecificationDto;
import com.cfs.DriveXchange.Repository.CarRepository;
import com.cfs.DriveXchange.Repository.CarSpecificationRepository;
import com.cfs.DriveXchange.entity.Car;
import com.cfs.DriveXchange.entity.CarSpecification;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Data
@RequiredArgsConstructor
public class CarSpecificationService {

    private final CarSpecificationRepository carSpecificationRepository;
    private final CarRepository carRepository;

    public void save(CarSpecificationDto carSpecification)
    {
        Car car = carRepository.findById(carSpecification.getCarId())
                .orElseThrow(()-> new RuntimeException("Car not found"));

        CarSpecification spec = new CarSpecification();
        spec.setCar(car);
        spec.setEngineCc(carSpecification.getEngineCc());
        spec.setPower(carSpecification.getPower());
        spec.setMileage(carSpecification.getMilage());
        spec.setBodyType(carSpecification.getBodyType());
        spec.setSeatingCapacity(carSpecification.getSeatCapacity());
        spec.setTorque(carSpecification.getTorque());

        carSpecificationRepository.save(spec);
    }
}
