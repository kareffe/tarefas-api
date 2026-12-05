package com.example.tarefas.service;

import java.util.List;
import java.util.Optional;

import com.example.tarefas.dto.TarefaResponse;
import com.example.tarefas.dto.TarefaRequest;
import com.example.tarefas.exception.TarefaNaoEncontradaException;
import com.example.tarefas.model.StatusTarefa;
import com.example.tarefas.model.Tarefa;
import com.example.tarefas.model.Prioridade;
import com.example.tarefas.repository.TarefaRepository;
import org.assertj.core.api.Assert;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TarefaServiceTest {

    @Mock
    private TarefaRepository repository;

    @InjectMocks
    private TarefaService service;

    private Tarefa tarefaExistente(){
        Tarefa t = new Tarefa();
        t.setId(1L);
        t.setTitulo("Antigo");
        t.setPrioridade(Prioridade.MEDIA);
        return t;
    }

    @Test
    void criar_deveSalvarERetornarTarefaPendente(){
        TarefaRequest req = new TarefaRequest("Estudar", "JPA", Prioridade.ALTA, null);
        when(repository.save(any(Tarefa.class))).then(inv -> {
            Tarefa t = inv.getArgument(0);
            t.setId(1L);
            return t;
        });

        TarefaResponse resp = service.criar(req);

        assertThat(resp.id()).isEqualTo(1L);
        assertThat(resp.titulo()).isEqualTo("Estudar");
        assertThat(resp.status()).isEqualTo(StatusTarefa.PENDENTE);
    }

    @Test
    void buscar_quandoNaoExiste_deveLancarExcecao(){
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.buscar(99L))
                .isInstanceOf(TarefaNaoEncontradaException.class)
                .hasMessageContaining("99");
    }

    @Test
    void atualizar_deveAlteraOsCampos(){
        when(repository.findById(1L)).thenReturn(Optional.of(tarefaExistente()));
        TarefaRequest req = new TarefaRequest("Novo", "Desc", Prioridade.BAIXA, StatusTarefa.CONCLUIDA);
        TarefaResponse resp = service.atualizar(1L, req);

        assertThat(resp.titulo()).isEqualTo("Novo");
        assertThat(resp.prioridade()).isEqualTo(Prioridade.BAIXA);
        assertThat(resp.status()).isEqualTo(StatusTarefa.CONCLUIDA);
    }

    @Test
    void listar_comStatus_deveUsarFindByStatus(){
        when(repository.findByStatus(StatusTarefa.PENDENTE)).thenReturn(List.of(tarefaExistente()));

        List<TarefaResponse> lista = service.listar(StatusTarefa.PENDENTE);

        assertThat(lista).hasSize(1);
        verify(repository, never()).findAll();
    }

    @Test
    void listar_semStatus_deveUsarFindAll(){
        when(repository.findAll()).thenReturn(List.of(tarefaExistente()));

        List<TarefaResponse> lista = service.listar(null);

        assertThat(lista).hasSize(1);
        verify(repository, never()).findByStatus(any());
    }

    @Test
    void excluir_deveRemoverTarefa(){
        Tarefa existente = tarefaExistente();
        when(repository.findById(1L)).thenReturn(Optional.of(existente));

        service.excluir(1L);

        verify(repository).delete(existente);
    }
}
