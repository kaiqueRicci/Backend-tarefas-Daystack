package dev.kaiquericci.api_todolist_tarefas.controllers;

import dev.kaiquericci.api_todolist_tarefas.dto.BuscarTarefasResponse;
import dev.kaiquericci.api_todolist_tarefas.dto.CadastrarTarefaRequest;
import dev.kaiquericci.api_todolist_tarefas.dto.CadastrarTarefaResponse;
import dev.kaiquericci.api_todolist_tarefas.services.TarefaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("api/v1/tarefas")
@RequiredArgsConstructor
public class TarefaController {

    private final TarefaService tarefaService;

    @PostMapping
    public ResponseEntity<CadastrarTarefaResponse> cadastarTarefa(Authentication authentication, @RequestBody @Valid  CadastrarTarefaRequest request){
        var email = authentication.getName();
        var response = tarefaService.cadastrarTarefa(email, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<BuscarTarefasResponse>> buscarTarefas(Authentication authentication){
        var email = authentication.getName();
        var response = tarefaService.buscarTarefas(email);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("filtrar")
    public ResponseEntity<List<BuscarTarefasResponse>> buscarPorPrioridadeECategoria(@RequestParam String prioridade, @RequestParam String categoria, Authentication authentication){
        var email = authentication.getName();
        var response = tarefaService.buscarPorPrioridadeECategoria(prioridade, categoria, email);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("{idTarefa}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarTarefa(Authentication authentication ,@PathVariable Long idTarefa){
        var emailUsuario = authentication.getName();
        tarefaService.deletarTarefa(idTarefa, emailUsuario);
    }

    @PutMapping("{idTarefa}")
    public ResponseEntity<CadastrarTarefaResponse> atualizarTarefa(@RequestBody @Valid  CadastrarTarefaRequest request, Authentication authentication, @PathVariable Long idTarefa){
        var emailUsuario = authentication.getName();
        var response = tarefaService.atualizarTarefa(idTarefa, emailUsuario, request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
