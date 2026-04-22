package com.cfs.DriveXchange.Services;

import com.cfs.DriveXchange.Dto.*;
import com.cfs.DriveXchange.Repository.*;
import com.cfs.DriveXchange.entity.*;
import com.cfs.DriveXchange.exception.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final CarRepository carRepository;

    public BookingResponseDto create(BookingRequestDto dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User", "id", dto.getUserId()));

        Car car = carRepository.findById(dto.getCarId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Car", "id", dto.getCarId()));

        if (bookingRepository.existsByUserIdAndCarIdAndPreferredDate(
                dto.getUserId(), dto.getCarId(), dto.getPreferredDate())) {

            throw new DuplicateResourceException(
                    "Booking", "time slot",
                    "User already booked this car at this time"
            );
        }

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setCar(car);
        booking.setPreferredDate(dto.getPreferredDate());

        Booking saved = bookingRepository.save(booking);

        return mapToDto(saved);
    }

    public List<BookingResponseDto> getByUser(Long userId) {

        return bookingRepository.findByUserId(userId)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public BookingResponseDto updateStatus(Long bookingId, BookingStatus status) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Booking", "id", bookingId));

        booking.setStatus(status);

        return mapToDto(bookingRepository.save(booking));
    }

    private BookingResponseDto mapToDto(Booking booking) {

        return new BookingResponseDto(
                booking.getId(),
                booking.getUser().getId(),
                booking.getCar().getId(),
                booking.getPreferredDate(),
                booking.getStatus(),
                booking.getCreatedAt()
        );
    }
}