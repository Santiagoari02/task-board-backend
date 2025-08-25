package com.santiago.task_board.services;

import com.santiago.task_board.dtos.TaskRequestDto;
import com.santiago.task_board.dtos.TaskResponseDto;
import com.santiago.task_board.repositories.TaskRepository;
import com.santiago.task_board.repositories.UserRepository;
import com.santiago.task_board.schemas.Task;
import com.santiago.task_board.schemas.User;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    public TaskServiceImpl(TaskRepository taskRepository, UserRepository userRepository, ModelMapper modelMapper) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public Task save(Task task) {
        return taskRepository.save(task);
    }

    @Override
    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    @Override
    public Task findById(Integer id) {
        return taskRepository.findById(id).get();
    }

    @Override
    public void deleteById(Integer id) {
        taskRepository.deleteById(id);
    }

    @Override
    public TaskResponseDto createTask(TaskRequestDto taskRequestDto, Integer idUser) {
        User user = userRepository.findById(idUser)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Task newTask = modelMapper.map(taskRequestDto, Task.class);
        newTask.setUser(user);
        Task savedTask = taskRepository.save(newTask);
        return modelMapper.map(savedTask, TaskResponseDto.class);
    }

    @Override
    public List<TaskResponseDto> findAllTasks(){
        List<Task> tasks = taskRepository.findAll();
        return tasks.stream()
                .map(task -> modelMapper.map(task, TaskResponseDto.class))
                .collect(Collectors.toList());
    };

    @Override
    public TaskResponseDto findTaskById(Integer id) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("No existe la tarea."));
        return modelMapper.map(task, TaskResponseDto.class);
    }

    @Override
    public TaskResponseDto updateTaskById(TaskRequestDto taskRequestDto, Integer idTask) {
        Task taskDb = findById(idTask);
        taskDb.setTitle(taskRequestDto.getTitle());
        if (taskRequestDto.getTitle() == null || taskRequestDto.getTitle().isEmpty()) {
            throw new IllegalArgumentException("El título de la tarea no puede estar vacío.");
        }
        Task updatedTask = taskRepository.save(taskDb);
        return modelMapper.map(updatedTask, TaskResponseDto.class);
    }
}
