package com.cfs.DriveXchange.Repository;

import com.cfs.DriveXchange.entity.Car;
import com.cfs.DriveXchange.entity.CarImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CarImageRepository extends JpaRepository<CarImage, Long> {

    List<CarImage> findByCar(Car car);

    Optional<CarImage> findByCarAndPrimaryTrue(Car car);
}