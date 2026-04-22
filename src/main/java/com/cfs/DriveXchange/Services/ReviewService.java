package com.cfs.DriveXchange.Services;

import com.cfs.DriveXchange.Dto.ReviewRequestDto;
import com.cfs.DriveXchange.Repository.*;
import com.cfs.DriveXchange.entity.*;
import com.cfs.DriveXchange.exception.BadRequestException;
import com.cfs.DriveXchange.exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final CarRepository carRepository;
    private final DealerRepository dealerRepository;

    @Transactional
    public void addReview(ReviewRequestDto dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User", "id", dto.getUserId()));

        Review review = new Review();
        review.setUser(user);
        review.setRating(dto.getRating());
        review.setComment(dto.getComment());

        if (dto.getCarId() != null && dto.getDealerId() != null) {
            throw new BadRequestException("Review can be either car or dealer, not both");
        }

        if (dto.getCarId() != null) {
            Car car = carRepository.findById(dto.getCarId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Car", "id", dto.getCarId()));
            review.setCar(car);
        } else if (dto.getDealerId() != null) {
            Dealer dealer = dealerRepository.findById(dto.getDealerId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Dealer", "id", dto.getDealerId()));
            review.setDealer(dealer);
        } else {
            throw new BadRequestException("Either carId or dealerId must be provided");
        }

        reviewRepository.save(review);
    }

    @Transactional
    public void save(ReviewRequestDto dto) {
        addReview(dto);
    }

    public List<Review> getReviewsByCar(Long carId) {

        if (!carRepository.existsById(carId)) {
            throw new ResourceNotFoundException("Car", "id", carId);
        }

        return reviewRepository.findByCarId(carId);  // ✔ fixed
    }

    public List<Review> getReviewsByDealer(Long dealerId) {

        if (!dealerRepository.existsById(dealerId)) {
            throw new ResourceNotFoundException("Dealer", "id", dealerId);
        }

        return reviewRepository.findByDealerId(dealerId);  // ✔ fixed
    }
}
