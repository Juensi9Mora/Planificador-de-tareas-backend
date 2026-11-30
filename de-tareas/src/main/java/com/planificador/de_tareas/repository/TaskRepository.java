package com.planificador.de_tareas.repository;

import com.planificador.de_tareas.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
