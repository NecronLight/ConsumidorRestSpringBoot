package br.com.fiap.springconsumidor.dto;

import br.com.fiap.springconsumidor.model.Reclamacao;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data // Gera Getters, Setters, toString, equals e hashCode (Lombok)
public class ReclamacaoRequest {

    @NotBlank(message = "O título da reclamação é obrigatório.")
    @Size(min = 10, max = 100, message = "O título deve ter entre 10 e 100 caracteres.")
    private String titulo;

    @NotBlank(message = "A descrição da reclamação é obrigatória.")
    @Size(min = 50, max = 2000, message = "A descrição deve ter entre 50 e 2000 caracteres.")
    private String descricao;

    @NotBlank(message = "O ID do consumidor é obrigatório para registro.")
    private String consumidorId;

    @NotNull(message = "O status da reclamação é obrigatório na atualização.")
    private Reclamacao.StatusReclamacao status; // Usado apenas no PUT
}
