package com.santiago.task_board.controllers;

import com.santiago.task_board.dtos.UserRequestDto;
import com.santiago.task_board.dtos.UserResponseDto;
import com.santiago.task_board.schemas.User;
import com.santiago.task_board.services.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserResponseDto createUser(@RequestBody UserRequestDto userRequestDto) {
        return userService.createUser(userRequestDto);
    }

    @GetMapping
    public List<UserResponseDto> findAllUsers(){
        return userService.findAllUsers();
    }

    @GetMapping("/{id}")
    public UserResponseDto findUserById(@PathVariable Integer id) {
        return userService.findUserById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Integer id) {
        userService.deleteById(id);
    }

    @PutMapping("/{idUser}")
    public UserResponseDto updateUserById(@RequestBody UserRequestDto userRequestDto,@PathVariable Integer idUser){
        return userService.updateUserById(userRequestDto, idUser);
    }
}
