package com.santiago.task_board.repositories;

import com.santiago.task_board.schemas.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Integer> {
}
