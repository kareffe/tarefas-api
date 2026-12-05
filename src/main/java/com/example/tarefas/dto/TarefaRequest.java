package com.example.tarefas.dto;

import com.example.tarefas.model.Prioridade;
import com.example.tarefas.model.StatusTarefa;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TarefaRequest(
        @NotBlank(message = "O titulo é obrigatório!")
        @Size(max = 100, message = "O titulo deve ter no máximo 100 caracteres")
        String titulo,

        @Size(max = 500, message = "A descrição deve ter no máximo 500 caracteres")
        String descricao,

        @NotNull(message = "A prioridade é obrigatoria")
        Prioridade prioridade,

        StatusTarefa status

){}


