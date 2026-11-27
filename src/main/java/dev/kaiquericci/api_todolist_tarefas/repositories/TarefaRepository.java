package dev.kaiquericci.api_todolist_tarefas.repositories;

import dev.kaiquericci.api_todolist_tarefas.entities.Tarefa;
import dev.kaiquericci.api_todolist_tarefas.enums.Categoria;
import dev.kaiquericci.api_todolist_tarefas.enums.Prioridade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    List<Tarefa> findAllByEmailUsuario(String emailUsuario);
    List<Tarefa> findAllByPrioridadeAndCategoriaAndEmailUsuario(Prioridade prioridade, Categoria categoria, String emailUsuario);
}
