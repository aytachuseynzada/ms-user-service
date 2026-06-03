package com.example.msuserservice.service;

import com.example.msuserservice.dao.dto.UserRequestDto;
import com.example.msuserservice.dao.dto.UserResponseDto;
import com.example.msuserservice.dao.entity.UserEntity;
import com.example.msuserservice.exception.UserNotFoundException;
import com.example.msuserservice.mapper.UserMapper;
import com.example.msuserservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public void createUser(UserRequestDto dto){
        var user = UserMapper.mapToEntity(dto);
        userRepository.save(user);
    }
    public UserResponseDto getUserById(Long id){
        var user = fetchUserIfExists(id);
            return UserMapper.mapToDto(user);
    }
    public List<UserResponseDto> getAllUsers(){
        var users = userRepository.findAll()
                .stream()
                .map(UserMapper::mapToDto)
                .toList();
        return users;
    }
    public void updateUser(Long id, UserRequestDto dto){
        var user = fetchUserIfExists(id);
        UserMapper.updateEntity(user,dto);
    }
    public void deleteUserById(Long id){
        var user = fetchUserIfExists(id);
        userRepository.delete(user);
    }
    private UserEntity fetchUserIfExists(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("USER NOT FOUND"));
    }
}
