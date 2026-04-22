package com.cfs.DriveXchange.Services;

import com.cfs.DriveXchange.Dto.WishlistDto;
import com.cfs.DriveXchange.Repository.CarRepository;
import com.cfs.DriveXchange.Repository.UserRepository;
import com.cfs.DriveXchange.Repository.WishlistRepository;
import com.cfs.DriveXchange.entity.Car;
import com.cfs.DriveXchange.entity.User;
import com.cfs.DriveXchange.entity.Wishlist;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Service
@RestControllerAdvice
public class WishlistService {

    private final WishlistRepository wishlistRepository;
    private final UserRepository userRepository;
    private final CarRepository carRepository;

    public WishlistService(WishlistRepository wishlistRepository,UserRepository userRepository,CarRepository carRepository)
    {
        this.wishlistRepository=wishlistRepository;
        this.userRepository=userRepository;
        this.carRepository=carRepository;
    }

    public void add(WishlistDto dto)
    {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(()-> new RuntimeException("User not found"));

        Car car = carRepository.findById(dto.getCarId())
                .orElseThrow(()-> new RuntimeException("Car not found"));

        Wishlist wishlist = new Wishlist();
        wishlist.setUser(user);
        wishlist.setCar(car);

        wishlistRepository.save(wishlist);
    }

    public void remove(Long userId , Long carId){
        wishlistRepository.deleteById(userId);
        wishlistRepository.deleteById(carId);
    }
}
