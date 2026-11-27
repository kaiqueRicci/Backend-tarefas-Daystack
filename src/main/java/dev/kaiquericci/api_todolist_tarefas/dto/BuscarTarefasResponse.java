package dev.kaiquericci.api_todolist_tarefas.dto;

public record BuscarTarefasResponse(
        Long idTarefa,
        String nome,
        String prioridade,
        String categoria,
        String comentario
) {
}
