package dev.kaiquericci.api_todolist_tarefas.entities;

import dev.kaiquericci.api_todolist_tarefas.enums.Categoria;
import dev.kaiquericci.api_todolist_tarefas.enums.Prioridade;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;


@Entity
@Table(name = "tarefas")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 50)
    private String nome;
    @Enumerated(EnumType.STRING)
    private Prioridade prioridade;
    @Enumerated(EnumType.STRING)
    private Categoria categoria;
    @Column(length = 100)
    private String comentario;
    @Column(nullable = false, name = "email_usuario")
    private String emailUsuario;
    @Column(nullable = false)
    @CreationTimestamp
    private LocalDateTime dataHoraCriacao;
}
