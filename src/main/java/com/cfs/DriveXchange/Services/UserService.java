package com.cfs.DriveXchange.Services;

import com.cfs.DriveXchange.Dto.UserRequestDto;
import com.cfs.DriveXchange.Dto.UserResponseDto;
import com.cfs.DriveXchange.Repository.UserRepository;
import com.cfs.DriveXchange.entity.User;
import com.cfs.DriveXchange.exception.BadRequestException;
import com.cfs.DriveXchange.exception.DuplicateResourceException;
import com.cfs.DriveXchange.exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public UserResponseDto create(UserRequestDto userRequest) {

        if (userRequest.getRole() == null) {
            throw new BadRequestException("Role is required");
        }

        if (userRepository.existsByEmail(userRequest.getEmail())) {
            throw new DuplicateResourceException("User", "email", userRequest.getEmail());
        }

        if (userRepository.existsByPhoneNumber(userRequest.getPhone())) {
            throw new DuplicateResourceException("User", "phone", userRequest.getPhone());
        }

        User user = new User();
        user.setName(userRequest.getName());
        user.setEmail(userRequest.getEmail());
        user.setPhoneNumber(userRequest.getPhone());
        user.setCity(userRequest.getCity());
        user.setAddress(userRequest.getAddress());
        user.setPasswordHash(userRequest.getPassword());
        user.setRole(userRequest.getRole());

        User saved = userRepository.save(user);

        return mapToDto(saved);
    }

    public UserResponseDto getById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User", "id", id));

        return mapToDto(user);
    }

    private UserResponseDto mapToDto(User user) {

        UserResponseDto dto = new UserResponseDto();

        dto.setUserId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhoneNumber());
        dto.setCity(user.getCity());
        dto.setAddress(user.getAddress());
        dto.setRole(user.getRole());

        return dto;
    }
}
