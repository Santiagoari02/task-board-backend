package com.santiago.task_board.services;

import com.santiago.task_board.dtos.UserRequestDto;
import com.santiago.task_board.dtos.UserResponseDto;
import com.santiago.task_board.schemas.User;

import java.util.List;

public interface UserService {
    User save(User user);
    List<User> findAll();
    User findById(Integer id);
    void deleteById(Integer id);

    UserResponseDto createUser(UserRequestDto userRequestDto);
    List<UserResponseDto> findAllUsers();
    UserResponseDto findUserById(Integer id);
    UserResponseDto updateUserById(UserRequestDto userRequestDto, Integer idUser);
}
