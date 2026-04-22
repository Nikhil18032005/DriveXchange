package com.cfs.DriveXchange.Repository;

import com.cfs.DriveXchange.entity.InspectionReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InspectionReportRepository extends JpaRepository<InspectionReport,Long> {

    Optional<InspectionReport> findByCarId(Long carId);

    boolean existsByCarId(Long carId);
}
