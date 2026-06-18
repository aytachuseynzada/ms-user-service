package com.example.msuserservice.mapper;

import com.example.msuserservice.dao.dto.UserRequestDto;
import com.example.msuserservice.dao.dto.UserResponseDto;
import com.example.msuserservice.dao.entity.UserEntity;
import com.example.msuserservice.dao.entity.UserStatus;

public interface UserMapper {
     static UserEntity mapToEntity(UserRequestDto dto) {
        return UserEntity.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .status(UserStatus.ACTIVE)
                .build();
    }
     static UserResponseDto mapToDto(UserEntity user){
        return UserResponseDto.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .build();
    }
     static void updateEntity(UserEntity user, UserRequestDto dto) {
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
    }
}
