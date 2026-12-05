package com.example.tarefas.service;

import com.example.tarefas.dto.TarefaRequest;
import com.example.tarefas.dto.TarefaResponse;
import com.example.tarefas.model.StatusTarefa;
import com.example.tarefas.model.Tarefa;
import com.example.tarefas.exception.TarefaNaoEncontradaException;
import com.example.tarefas.repository.TarefaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefaService{

    private final TarefaRepository repository;

    @Transactional
    public TarefaResponse criar(TarefaRequest req){
        Tarefa t = new Tarefa();
        t.setTitulo(req.titulo());
        t.setDescricao(req.descricao());
        t.setPrioridade(req.prioridade());
        if (req.status() != null) t.setStatus(req.status());
        return TarefaResponse.de(repository.save(t));
    }

    @Transactional(readOnly = true)
    public List<TarefaResponse> listar(StatusTarefa status){
        List<Tarefa> tarefas = (status == null) ? repository.findAll() : repository.findByStatus(status);
        return  tarefas.stream().map(TarefaResponse::de).toList();

    }

    @Transactional(readOnly = true)
    public TarefaResponse buscar(Long id) {
        return TarefaResponse.de(obter(id));
    }

    @Transactional
    public TarefaResponse atualizar(Long id, TarefaRequest req){
        Tarefa t = obter(id);
        t.setTitulo(req.titulo());
        t.setDescricao(req.descricao());
        t.setPrioridade(req.prioridade());
        if (req.status() != null) t.setStatus(req.status());
        return TarefaResponse.de(t);
    }

    @Transactional
    public void excluir(Long id){
        repository.delete(obter(id));
    }

    private Tarefa obter(Long id){
        return repository.findById(id).orElseThrow(() -> new TarefaNaoEncontradaException(id));
    }
}
