package com.ashok.it.mymartuserservice.impl;

import com.ashok.it.mymartuserservice.Dto.UserRequestDto;
import com.ashok.it.mymartuserservice.Dto.UserResponseDto;
import com.ashok.it.mymartuserservice.Entity.User;
import com.ashok.it.mymartuserservice.Repository.UserRepository;
import com.ashok.it.mymartuserservice.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public UserResponseDto createUser(UserRequestDto userRequestDto) {
        if (userRepository.existsByEmail(userRequestDto.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        if (userRepository.existsByMobile(userRequestDto.getMobile())) {
            throw new RuntimeException("Mobile number already exists");
        }

        User user = new User();
        user.setFirstName(userRequestDto.getFirstName());
        user.setLastName(userRequestDto.getLastName());
        user.setEmail(userRequestDto.getEmail());
        user.setMobile(userRequestDto.getMobile());
        user.setPassword(userRequestDto.getPassword());
        user.setRole(userRequestDto.getRole());
        user.setStatus(userRequestDto.getStatus() != null ? userRequestDto.getStatus() : "ACTIVE");
        user.setCreatedAt(LocalDateTime.now().format(formatter));

        User savedUser = userRepository.save(user);
        return convertToResponseDto(savedUser);
    }

    @Override
    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return convertToResponseDto(user);
    }

    @Override
    public UserResponseDto getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        return convertToResponseDto(user);
    }

    @Override
    public UserResponseDto getUserByMobile(String mobile) {
        User user = userRepository.findByMobile(mobile)
                .orElseThrow(() -> new RuntimeException("User not found with mobile: " + mobile));
        return convertToResponseDto(user);
    }

    @Override
    public List<UserResponseDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponseDto updateUser(Long id, UserRequestDto userRequestDto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        if (userRequestDto.getEmail() != null && !userRequestDto.getEmail().equals(user.getEmail())) {
            if (userRepository.existsByEmail(userRequestDto.getEmail())) {
                throw new RuntimeException("Email already exists");
            }
            user.setEmail(userRequestDto.getEmail());
        }

        if (userRequestDto.getMobile() != null && !userRequestDto.getMobile().equals(user.getMobile())) {
            if (userRepository.existsByMobile(userRequestDto.getMobile())) {
                throw new RuntimeException("Mobile number already exists");
            }
            user.setMobile(userRequestDto.getMobile());
        }

        if (userRequestDto.getFirstName() != null) {
            user.setFirstName(userRequestDto.getFirstName());
        }
        if (userRequestDto.getLastName() != null) {
            user.setLastName(userRequestDto.getLastName());
        }
        if (userRequestDto.getPassword() != null) {
            user.setPassword(userRequestDto.getPassword());
        }
        if (userRequestDto.getRole() != null) {
            user.setRole(userRequestDto.getRole());
        }
        if (userRequestDto.getStatus() != null) {
            user.setStatus(userRequestDto.getStatus());
        }

        User updatedUser = userRepository.save(user);
        return convertToResponseDto(updatedUser);
    }

    @Override
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        userRepository.delete(user);
    }

    private UserResponseDto convertToResponseDto(User user) {
        UserResponseDto responseDto = new UserResponseDto();
        responseDto.setId(user.getId());
        responseDto.setFirstName(user.getFirstName());
        responseDto.setLastName(user.getLastName());
        responseDto.setEmail(user.getEmail());
        responseDto.setMobile(user.getMobile());
        responseDto.setRole(user.getRole());
        responseDto.setStatus(user.getStatus());
        responseDto.setCreatedAt(user.getCreatedAt());
        return responseDto;
    }
}
