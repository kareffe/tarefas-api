package com.example.tarefas.controller;

import com.example.tarefas.dto.TarefaResponse;
import com.example.tarefas.exception.TarefaNaoEncontradaException;
import com.example.tarefas.model.Prioridade;
import com.example.tarefas.model.StatusTarefa;
import com.example.tarefas.service.TarefaService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TarefaController.class)
class TarefaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TarefaService service;

    private TarefaResponse resposta() {
        return new TarefaResponse(1L, "Estudar", "JPA",
                StatusTarefa.PENDENTE, Prioridade.ALTA, LocalDateTime.now());
    }

    @Test
    void criar_comDadosValidos_deveRetornar201() throws Exception {
        when(service.criar(any())).thenReturn(resposta());

        mockMvc.perform(post("/api/tarefas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"titulo":"Estudar","descricao":"JPA","prioridade":"ALTA"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.titulo").value("Estudar"))
                .andExpect(jsonPath("$.status").value("PENDENTE"));
    }

    @Test
    void criar_comTituloVazio_deveRetornar400ComCampos() throws Exception {
        mockMvc.perform(post("/api/tarefas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"titulo":"","prioridade":"ALTA"}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.mensagem").value("Dados inválidos"))
                .andExpect(jsonPath("$.campos.titulo").value("O titulo é obrigatório!"));
    }

    @Test
    void criar_comPrioridadeInvalida_deveRetornar400() throws Exception {
        mockMvc.perform(post("/api/tarefas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"titulo":"Estudar","prioridade":"URGENTE"}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void listar_deveRetornar200ComLista() throws Exception {
        when(service.listar(null)).thenReturn(List.of(resposta()));

        mockMvc.perform(get("/api/tarefas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].titulo").value("Estudar"));
    }

    @Test
    void listar_comFiltroDeStatus_deveRepassarOStatusAoService() throws Exception {
        when(service.listar(StatusTarefa.CONCLUIDA)).thenReturn(List.of());

        mockMvc.perform(get("/api/tarefas").param("status", "CONCLUIDA"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));

        verify(service).listar(StatusTarefa.CONCLUIDA);
    }

    @Test
    void buscar_quandoNaoExiste_deveRetornar404() throws Exception {
        when(service.buscar(99L)).thenThrow(new TarefaNaoEncontradaException(99L));

        mockMvc.perform(get("/api/tarefas/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensagem").value("Tarefa não encontrada:99"));
    }

    @Test
    void excluir_deveRetornar204() throws Exception {
        doNothing().when(service).excluir(1L);

        mockMvc.perform(delete("/api/tarefas/1"))
                .andExpect(status().isNoContent());

        verify(service).excluir(1L);
    }
}