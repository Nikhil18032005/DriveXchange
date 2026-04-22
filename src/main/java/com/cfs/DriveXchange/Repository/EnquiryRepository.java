package com.cfs.DriveXchange.Repository;

import com.cfs.DriveXchange.entity.Enquiry;
import com.cfs.DriveXchange.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnquiryRepository extends JpaRepository<Enquiry,Long> {

    List<Enquiry> findByUserId(Long userId);
    List<Enquiry> findByUserUserId( Long userId);
    List<Enquiry> findBySellerUserId(Long sellerId);

    List<Enquiry> findBySeller(User seller);

    List<Enquiry> findByUser(User user);
}
