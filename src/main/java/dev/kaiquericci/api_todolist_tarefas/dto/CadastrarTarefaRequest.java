package dev.kaiquericci.api_todolist_tarefas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public record CadastrarTarefaRequest(
        @NotBlank
        String nome,
        @NotBlank
        String prioridade,
        @NotBlank
        String categoria,
        @Size(min = 1, max = 100)
        String comentario

) {
}
