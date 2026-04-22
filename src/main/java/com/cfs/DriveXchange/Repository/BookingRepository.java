package com.cfs.DriveXchange.Repository;

import com.cfs.DriveXchange.entity.Booking;
import com.cfs.DriveXchange.entity.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserId(Long userId);

    List<Booking> findByCarId(Long carId);

    List<Booking> findByStatus(BookingStatus status);

    boolean existsByUserIdAndCarIdAndPreferredDate(
            Long userId, Long carId, LocalDateTime preferredDate
    );
}