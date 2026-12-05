package com.example.tarefas.exception;

import java.time.LocalDateTime;
import java.util.Map;

public record ErroResponse(
        int status,
        String mensagem,
        Map<String, String> campos,
        LocalDateTime timestamp
) {}
