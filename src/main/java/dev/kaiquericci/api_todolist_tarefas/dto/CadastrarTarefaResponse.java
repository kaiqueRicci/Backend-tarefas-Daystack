package dev.kaiquericci.api_todolist_tarefas.dto;

import java.time.LocalDateTime;


public record CadastrarTarefaResponse(
        Long idTarefa,
        String nome,
        String prioridade,
        String categoria,
        String comentario,
        String emailUsuario,
        LocalDateTime dataHoraCriacao

) {
}
