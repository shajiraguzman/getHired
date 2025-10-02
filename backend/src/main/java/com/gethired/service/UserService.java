package com.gethired.service;

import com.gethired.repository.UserRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.gethired.model.User;
import com.gethired.dto.UserDto;

@Service
public class UserService {
    
    UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
            .map(this::userToDto)
            .toList();
    }
    
    public UserDto getUser(Long userId) {
        return userToDto(userRepository.getReferenceById(userId));
    }
    
    public UserDto addNewUser(User newUser) {
        Optional<User> ifFound = userRepository.findByEmail(newUser.getEmail());
        return userToDto(userRepository.getReferenceById(userId));
    }

    private UserDto userToDto (User user) {
        return new UserDto(user.getId(), user.getEmail(), user.getName(), user.getPassword());
    }
}
