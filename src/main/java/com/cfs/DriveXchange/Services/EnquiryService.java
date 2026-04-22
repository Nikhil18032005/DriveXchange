package com.cfs.DriveXchange.Services;

import com.cfs.DriveXchange.Dto.EnquiryDto;
import com.cfs.DriveXchange.Repository.CarRepository;
import com.cfs.DriveXchange.Repository.EnquiryRepository;
import com.cfs.DriveXchange.Repository.UserRepository;
import com.cfs.DriveXchange.entity.Car;
import com.cfs.DriveXchange.entity.Enquiry;
import com.cfs.DriveXchange.entity.User;
import com.cfs.DriveXchange.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EnquiryService {

    private final EnquiryRepository enquiryRepository;
    private final UserRepository userRepository;
    private final CarRepository carRepository;

    // ✅ CREATE
    public EnquiryDto create(EnquiryDto dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User", "id", dto.getUserId()));

        User seller = userRepository.findById(dto.getSellerId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User", "id", dto.getSellerId()));

        Car car = carRepository.findById(dto.getCarId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Car", "id", dto.getCarId()));

        Enquiry enquiry = new Enquiry();
        enquiry.setUser(user);
        enquiry.setSeller(seller);
        enquiry.setCar(car);
        enquiry.setMessage(dto.getMessage());

        Enquiry saved = enquiryRepository.save(enquiry);

        return mapToDto(saved);
    }

    // ✅ REQUIRED (your controller needs this)
    public List<EnquiryDto> getByUser(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User", "id", userId));

        List<Enquiry> enquiries = enquiryRepository.findByUser(user);

        return enquiries.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    // ✅ OPTIONAL (but good design)
    public List<EnquiryDto> getBySeller(Long sellerId) {

        User seller = userRepository.findById(sellerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User", "id", sellerId));

        List<Enquiry> enquiries = enquiryRepository.findBySeller(seller);

        return enquiries.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    // ✅ COMMON MAPPER (avoids duplication)
    private EnquiryDto mapToDto(Enquiry enquiry) {
        return new EnquiryDto(
                enquiry.getUser().getId(),
                enquiry.getSeller().getId(),
                enquiry.getCar().getId(),
                enquiry.getMessage()
        );
    }
}