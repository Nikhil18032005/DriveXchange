package com.cfs.DriveXchange.Repository;

import com.cfs.DriveXchange.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<Car ,Long> {

    List<Car> findByBrandIgnoreCase(String brand);
    List<Car> findByModelIgnoreCase(String model);
    List<Car> findByBrandAndModelAllIgnoreCase(String brand,String model);

    List<Car> findByFuelType(String fuelType);
    List<Car> findByTransmission(String transmission);

    List<Car> findByStatus(String status);
    List<Car> findBySellerUserId(Long sellerId);

    boolean existsByBrandAndModelAndVariantAndYearAndSellerUserId(
            String brand,
            String model,
            String variant,
            int year,
            Long sellerId
    );
}
