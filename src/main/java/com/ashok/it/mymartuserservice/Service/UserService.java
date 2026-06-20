package com.ashok.it.mymartuserservice.Service;

import com.ashok.it.mymartuserservice.Dto.UserRequestDto;
import com.ashok.it.mymartuserservice.Dto.UserResponseDto;

import java.util.List;

public interface UserService {

    UserResponseDto createUser(UserRequestDto userRequestDto);

    UserResponseDto getUserById(Long id);

    UserResponseDto getUserByEmail(String email);

    UserResponseDto getUserByMobile(String mobile);

    List<UserResponseDto> getAllUsers();

    UserResponseDto updateUser(Long id, UserRequestDto userRequestDto);

    void deleteUser(Long id);
}
