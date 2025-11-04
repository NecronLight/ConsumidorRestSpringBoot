package br.com.fiap.springconsumidor.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "RECLAMACAO")
@Data // Gera Getters, Setters, toString, equals e hashCode (Lombok)
@NoArgsConstructor
@AllArgsConstructor
public class Reclamacao {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "reclamacao_seq_generator")
    @SequenceGenerator(name = "reclamacao_seq_generator", sequenceName = "RECLAMACAO_SEQ", allocationSize = 1)
    private Long id;

    @Column(name = "TITULO", nullable = false)
    private String titulo;

    @Column(name = "DESCRICAO", nullable = false)
    private String descricao;

    // Enum para o status da reclamação
    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false)
    private StatusReclamacao status;

    @Column(name = "DATA_CRIACAO", nullable = false)
    private LocalDateTime dataCriacao;

    @Column(name = "CONSUMIDOR_ID", nullable = false)
    private String consumidorId;

    @PrePersist
    protected void onCreate() {
        this.dataCriacao = LocalDateTime.now();
    }

    public enum StatusReclamacao {
        RECEBIDA,
        EM_ANALISE,
        RESOLVIDA,
        CANCELADA
    }
}
