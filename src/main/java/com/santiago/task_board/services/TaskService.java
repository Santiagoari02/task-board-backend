package com.santiago.task_board.services;

import com.santiago.task_board.dtos.TaskRequestDto;
import com.santiago.task_board.dtos.TaskResponseDto;
import com.santiago.task_board.schemas.Task;

import java.util.List;

public interface TaskService {
    Task save(Task task);
    List<Task> findAll();
    Task findById(Integer id);
    void deleteById(Integer id);

    TaskResponseDto createTask(TaskRequestDto taskRequestDto, Integer idUser);
    List<TaskResponseDto> findAllTasks();
    TaskResponseDto findTaskById(Integer id);
    TaskResponseDto updateTaskById(TaskRequestDto taskRequestDto, Integer idTask);
}
