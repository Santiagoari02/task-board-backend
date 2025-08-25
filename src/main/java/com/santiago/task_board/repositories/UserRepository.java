package com.santiago.task_board.repositories;

import com.santiago.task_board.schemas.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
