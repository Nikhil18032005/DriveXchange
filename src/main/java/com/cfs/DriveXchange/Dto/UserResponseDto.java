package com.cfs.DriveXchange.Dto;

import com.cfs.DriveXchange.entity.User;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDto {

    private Long userId;
    private String name;
    private String email;
    private String phone;
    private String city;
    private String address;
    private User.Role role;
}
