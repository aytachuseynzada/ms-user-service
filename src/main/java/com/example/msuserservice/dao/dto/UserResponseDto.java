package com.example.msuserservice.dao.dto;

import lombok.*;

@Getter
@Setter
@Builder
public class UserResponseDto {
    private Long id;
    private String name;
    private String email;
    private String phone;
}
