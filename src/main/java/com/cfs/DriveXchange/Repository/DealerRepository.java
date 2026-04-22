package com.cfs.DriveXchange.Repository;

import com.cfs.DriveXchange.entity.CarImage;
import com.cfs.DriveXchange.entity.Dealer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DealerRepository extends JpaRepository<Dealer , Long> {

    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);
    List<Dealer> findByDealerNameContainingIgnoreCase(String name);

    List<Dealer> findByRatingGreaterThanEqual(Double minRating);
}
