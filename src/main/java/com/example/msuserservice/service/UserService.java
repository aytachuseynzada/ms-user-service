package com.example.msuserservice.service;

import com.example.msuserservice.dao.dto.UserRequestDto;
import com.example.msuserservice.dao.dto.UserResponseDto;
import com.example.msuserservice.dao.entity.UserEntity;
import com.example.msuserservice.dao.entity.UserStatus;
import com.example.msuserservice.exception.UserNotFoundException;
import com.example.msuserservice.mapper.UserMapper;
import com.example.msuserservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void createUser(UserRequestDto dto){
        var user = UserMapper.mapToEntity(dto);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        userRepository.save(user);
    }
    public UserResponseDto getUserById(Long id){
        var user = fetchUserIfExists(id);
            return UserMapper.mapToDto(user);
    }
    public Page<UserResponseDto> getAllUsers(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return userRepository.findAll(pageable)
                .map(UserMapper::mapToDto);
    }
    public void updateUser(Long id, UserRequestDto dto){
        var user = fetchUserIfExists(id);
        UserMapper.updateEntity(user,dto);
        userRepository.save(user);
    }
    public void deleteUserById(Long id){
        var user = fetchUserIfExists(id);
        user.setStatus(UserStatus.DELETED);
        userRepository.delete(user);
    }
    private UserEntity fetchUserIfExists(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("USER NOT FOUND"));
    }
}
