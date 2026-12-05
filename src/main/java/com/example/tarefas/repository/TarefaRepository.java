package com.example.tarefas.repository;

import com.example.tarefas.model.Tarefa;
import com.example.tarefas.model.StatusTarefa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TarefaRepository extends JpaRepository <Tarefa, Long> {
    List<Tarefa> findByStatus(StatusTarefa status);
}
