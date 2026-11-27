package dev.kaiquericci.api_todolist_tarefas.services;

import dev.kaiquericci.api_todolist_tarefas.dto.BuscarTarefasResponse;
import dev.kaiquericci.api_todolist_tarefas.dto.CadastrarTarefaRequest;
import dev.kaiquericci.api_todolist_tarefas.dto.CadastrarTarefaResponse;
import dev.kaiquericci.api_todolist_tarefas.entities.Tarefa;
import dev.kaiquericci.api_todolist_tarefas.enums.Categoria;
import dev.kaiquericci.api_todolist_tarefas.enums.Prioridade;
import dev.kaiquericci.api_todolist_tarefas.exceptions.TarefaNaoExisteException;
import dev.kaiquericci.api_todolist_tarefas.repositories.TarefaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
public class TarefaService {

    private final TarefaRepository tarefaRepository;

    public CadastrarTarefaResponse cadastrarTarefa(String email,CadastrarTarefaRequest request){
        var tarefa = toTarefaEntity(request, email);
        tarefaRepository.save(tarefa);
        return toCadastrarTarefaResponse(tarefa);
    }

    private CadastrarTarefaResponse toCadastrarTarefaResponse(Tarefa tarefa){
        return new CadastrarTarefaResponse(
                tarefa.getId(),
                tarefa.getNome(),
                tarefa.getPrioridade().toString(),
                tarefa.getCategoria().toString(),
                tarefa.getComentario(),
                tarefa.getEmailUsuario(),
                tarefa.getDataHoraCriacao()
        );
    }

    private Tarefa toTarefaEntity(CadastrarTarefaRequest request, String email){
        Tarefa tarefa = new Tarefa();
        tarefa.setNome(request.nome());
        tarefa.setPrioridade(Prioridade.valueOf(request.prioridade()));
        tarefa.setCategoria(Categoria.valueOf(request.categoria()));
        tarefa.setComentario(request.comentario());
        tarefa.setEmailUsuario(email);

        return tarefa;
    }

    public List<BuscarTarefasResponse> buscarTarefas(String emailUsuario){
        var tarefas = tarefaRepository.findAllByEmailUsuario(emailUsuario);
        return toListaTarefasResponse(tarefas);
    }

    private List<BuscarTarefasResponse> toListaTarefasResponse(List<Tarefa> tarefas){
        List<BuscarTarefasResponse> response = new ArrayList<>();
        for(Tarefa tarefa : tarefas){
            BuscarTarefasResponse tarefaResponse = new BuscarTarefasResponse(
                    tarefa.getId(),
                    tarefa.getNome(),
                    tarefa.getPrioridade().toString(),
                    tarefa.getCategoria().toString(),
                    tarefa.getComentario()
            );

            response.add(tarefaResponse);
        }
        return response;
    }

    public List<BuscarTarefasResponse> buscarPorPrioridadeECategoria( String prioridade, String categoria, String emailUsuario){
        var prioridadeEnum = Prioridade.valueOf(prioridade);
        var categoriaEnum = Categoria.valueOf(categoria);
        var tarefas = tarefaRepository.findAllByPrioridadeAndCategoriaAndEmailUsuario(prioridadeEnum, categoriaEnum, emailUsuario);
        return toListaTarefasResponse(tarefas);
    }

    public void deletarTarefa(Long idTarefa, String emailUsuario){
        var tarefa = tarefaRepository.findById(idTarefa).orElseThrow(
                () -> new TarefaNaoExisteException("Tarefa não encontrada.")
        );
        if(!tarefa.getEmailUsuario().equals(emailUsuario)){
            throw  new BadCredentialsException("Dados incorretos.");
        }

        tarefaRepository.deleteById(tarefa.getId());
    }

    public CadastrarTarefaResponse atualizarTarefa(Long idTarefa, String emailUsuario, CadastrarTarefaRequest request){
        var tarefa = tarefaRepository.findById(idTarefa).orElseThrow(
                () -> new TarefaNaoExisteException("Tarefa não encontrada."));
        if(!tarefa.getEmailUsuario().equals(emailUsuario)){
            throw  new BadCredentialsException("Dados incorretos.");
        }
        tarefa.setNome(request.nome());
        tarefa.setPrioridade(Prioridade.valueOf(request.prioridade()));
        tarefa.setCategoria(Categoria.valueOf(request.categoria()));
        tarefa.setComentario(request.comentario());
        tarefa.setEmailUsuario(emailUsuario);
        tarefaRepository.save(tarefa);
        return toCadastrarTarefaResponse(tarefa);
    }
}
