package com.example.tarefas.dto;

import com.example.tarefas.model.StatusTarefa;
import com.example.tarefas.model.Tarefa;
import com.example.tarefas.model.Prioridade;

import java.time.LocalDateTime;

public record TarefaResponse(
        Long id,
        String titulo,
        String descricao,
        StatusTarefa status,
        Prioridade prioridade,
        LocalDateTime criadaEm
){
    public static TarefaResponse de(Tarefa t){
        return new TarefaResponse(t.getId(),t.getTitulo(),t.getDescricao(),
                                t.getStatus(),t.getPrioridade(),t.getCriadaEm());
    }
}
