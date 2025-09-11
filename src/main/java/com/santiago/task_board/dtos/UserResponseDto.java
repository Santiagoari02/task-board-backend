package com.santiago.task_board.dtos;

import com.santiago.task_board.schemas.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDto {
    private Integer id;
    private String userName;
    private List<TaskResponseDto> tasks;
    private List<RoleDto> roles;
}
