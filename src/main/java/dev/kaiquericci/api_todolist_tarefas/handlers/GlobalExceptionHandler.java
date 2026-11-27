package dev.kaiquericci.api_todolist_tarefas.handlers;

import dev.kaiquericci.api_todolist_tarefas.exceptions.AcessoNegadoException;
import dev.kaiquericci.api_todolist_tarefas.exceptions.TarefaNaoExisteException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    /*
     * Tratamento dos erros de validação dos DTOs
     * Exemplo: @NotBlank, @Email, @Size, @Pattern etc.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationException(
            MethodArgumentNotValidException e) {

        var response = new HashMap<String, Object>();

        var errors = new HashMap<String, String>();

        e.getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                        errors.put(
                                error.getField(),
                                error.getDefaultMessage()
                        )
                );

        response.put("status", HttpStatus.BAD_REQUEST.value());
        response.put("erro", "Erro de validação.");
        response.put("campos", errors);
        response.put("dataHora", LocalDateTime.now());

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(response);
    }

    /*
     * Tratamento de erros para EmailJaCadastradoException
     */
    @ExceptionHandler(TarefaNaoExisteException.class)
    public ResponseEntity<Map<String, Object>> handleTarefaNaoExisteException(
            Exception e) {

        var response = new HashMap<String, Object>();

        response.put("status", HttpStatus.NOT_FOUND.value());
        response.put("erro", "Not Found.");
        response.put("mensagem", e.getMessage());
        response.put("dataHora", LocalDateTime.now());

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }

    /*
     * Tratamento de erros internos da aplicação
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleException(
            Exception e) {

        var response = new HashMap<String, Object>();

        response.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.put("erro", "Erro interno do servidor.");
        response.put("mensagem", e.getMessage());
        response.put("dataHora", LocalDateTime.now());

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(response);
    }

    @ExceptionHandler(AcessoNegadoException.class)
    public ResponseEntity<Map<String, Object>> handleAcessoNegadoException(
            Exception e) {

        var response = new HashMap<String, Object>();

        response.put("status", HttpStatus.UNAUTHORIZED.value());
        response.put("erro", "Acesso negado.");
        response.put("mensagem", e.getMessage());
        response.put("dataHora", LocalDateTime.now());

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(response);
    }
}