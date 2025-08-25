package com.santiago.task_board.controllers;

import com.santiago.task_board.dtos.TaskRequestDto;
import com.santiago.task_board.dtos.TaskResponseDto;
import com.santiago.task_board.schemas.Task;
import com.santiago.task_board.services.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/idUser")
    public TaskResponseDto createTask(@RequestBody TaskRequestDto taskRequestDto, @PathVariable Integer idUser) {
        return taskService.createTask(taskRequestDto, idUser);
    };

    @GetMapping
    public List<TaskResponseDto> findAllTasks(){
        return taskService.findAllTasks();
    }

    @GetMapping("/{id}")
    public TaskResponseDto findTaskById(@PathVariable Integer id) {
        return taskService.findTaskById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Integer id) {
        taskService.deleteById(id);
    }

    @PutMapping("/{idTask}")
    public TaskResponseDto updateTaskById(@RequestBody TaskRequestDto taskRequestDto, Integer idTask) {
        return taskService.updateTaskById(taskRequestDto, idTask);
    }
}
