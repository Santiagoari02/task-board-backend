package com.santiago.task_board.config;

import com.santiago.task_board.dtos.RoleDto;
import com.santiago.task_board.dtos.UserResponseDto;
import com.santiago.task_board.schemas.Role;
import com.santiago.task_board.schemas.User;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeMap;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Collections;
import java.util.stream.Collectors;

@Configuration
public class ModelMapperConfig {
    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        return modelMapper;
    }
}
