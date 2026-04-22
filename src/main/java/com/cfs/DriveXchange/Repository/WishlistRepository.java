package com.cfs.DriveXchange.Repository;

import com.cfs.DriveXchange.entity.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WishlistRepository extends JpaRepository<Wishlist, Long> {

    List<Wishlist> findByUserId(Long userId);

    boolean existsByUserIdAndCarId(Long userId, Long carId);

    void DeleteByUserIdAndCarId(Long userId, Long carId);

}
