package com.cfs.DriveXchange.Repository;

import com.cfs.DriveXchange.entity.CarSpecification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CarSpecificationRepository extends JpaRepository<CarSpecification,Long> {

    Optional<CarSpecification> findByCarId(Long carId);

    boolean existsByCarId(Long carId);
}
