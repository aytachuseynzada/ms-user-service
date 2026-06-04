package com.example.msuserservice.mapper;

import com.example.msuserservice.dao.dto.UserRequestDto;
import com.example.msuserservice.dao.dto.UserResponseDto;
import com.example.msuserservice.dao.entity.UserEntity;

public interface UserMapper {
    public static UserEntity mapToEntity(UserRequestDto dto) {
        return UserEntity.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .password(dto.getPassword())
                .build();
    }
    public static UserResponseDto mapToDto(UserEntity user){
        return UserResponseDto.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .build();
    }
    public static void updateEntity(UserEntity user, UserRequestDto dto) {
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
    }
}
