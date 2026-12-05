package com.example.tarefas.controller;

import com.example.tarefas.dto.TarefaResponse;
import com.example.tarefas.dto.TarefaRequest;
import com.example.tarefas.model.StatusTarefa;
import com.example.tarefas.service.TarefaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/api/tarefas")
@RequiredArgsConstructor

@Tag(name = "Tarefas", description = "Operações de CRUD com tarefas")
public class TarefaController {

    private final TarefaService service;

    @Operation(summary = "Cria uma nova tarefa")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TarefaResponse criar(@Valid @RequestBody TarefaRequest req){
        return service.criar(req);
    }

    @Operation(summary = "Lista tarefas, com filtro opcional por status")
    @GetMapping
    public List<TarefaResponse> listar(@RequestParam(required = false) StatusTarefa status){
        return service.listar(status);
    }

    @Operation(summary = "Busca uma tarefa pelo id")
    @GetMapping("/{id}")
    public TarefaResponse buscar(@PathVariable Long id){
        return service.buscar(id);
    }

    @Operation(summary = "Atualiza uma tarefa pelo id")
    @PutMapping("/{id}")
    public TarefaResponse atualizar(@PathVariable Long id, @Valid @RequestBody TarefaRequest req){
        return service.atualizar(id, req);
    }

    @Operation(summary = "Exclui uma tarefa pelo id")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id){
        service.excluir(id);
    }
}
