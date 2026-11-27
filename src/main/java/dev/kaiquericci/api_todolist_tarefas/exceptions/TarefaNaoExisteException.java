package dev.kaiquericci.api_todolist_tarefas.exceptions;

public class TarefaNaoExisteException extends RuntimeException {
    public TarefaNaoExisteException(String message) {
        super(message);
    }
}
