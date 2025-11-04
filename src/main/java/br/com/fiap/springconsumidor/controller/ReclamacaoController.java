package br.com.fiap.springconsumidor.controller;

import br.com.fiap.springconsumidor.dto.ReclamacaoRequest;
import br.com.fiap.springconsumidor.exception.ResourceNotFoundException;
import br.com.fiap.springconsumidor.model.Reclamacao;
import br.com.fiap.springconsumidor.repository.ReclamacaoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/reclamacoes")
public class ReclamacaoController {

    private final ReclamacaoRepository reclamacaoRepository;

    @Autowired
    public ReclamacaoController(ReclamacaoRepository reclamacaoRepository) {
        this.reclamacaoRepository = reclamacaoRepository;
    }

    // 1. POST /api/reclamacoes - Cadastra uma nova reclamação
    // (Endpoint Protegido por Spring Security)
    @PostMapping
    public ResponseEntity<Reclamacao> registrarReclamacao(@Valid @RequestBody ReclamacaoRequest request) {
        Reclamacao novaReclamacao = new Reclamacao();
        novaReclamacao.setTitulo(request.getTitulo());
        novaReclamacao.setDescricao(request.getDescricao());
        novaReclamacao.setConsumidorId(request.getConsumidorId());
        // Toda nova reclamação começa com o status RECEBIDA
        novaReclamacao.setStatus(Reclamacao.StatusReclamacao.RECEBIDA);
        novaReclamacao.setDataCriacao(LocalDateTime.now());

        Reclamacao salva = reclamacaoRepository.save(novaReclamacao);
        // Retorna 201 Created
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    // 2. GET /api/reclamacoes/{id} - Consulta detalhes de uma reclamação específica
    @GetMapping("/{id}")
    public ResponseEntity<Reclamacao> buscarReclamacaoPorId(@PathVariable Long id) {
        Reclamacao reclamacao = reclamacaoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reclamação não encontrada com o ID: " + id));

        // Retorna 200 OK
        return ResponseEntity.ok(reclamacao);
    }

    // 3. GET /api/reclamacoes?consumidorId=... - Lista todas as reclamações (ou por filtro)
    @GetMapping
    public ResponseEntity<List<Reclamacao>> listarReclamacoes(@RequestParam(required = false) String consumidorId) {
        List<Reclamacao> reclamacoes;

        if (consumidorId != null && !consumidorId.isEmpty()) {
            // Se o filtro for passado, busca apenas as do consumidor
            reclamacoes = reclamacaoRepository.findByConsumidorId(consumidorId);
        } else {
            // Caso contrário, lista todas (para administradores, por exemplo)
            reclamacoes = reclamacaoRepository.findAll();
        }

        // Retorna 200 OK com a lista (pode ser vazia)
        return ResponseEntity.ok(reclamacoes);
    }

    // 4. PUT /api/reclamacoes/{id}/status - Atualiza o status de uma reclamação
    // (Endpoint Protegido por Spring Security)
    @PutMapping("/{id}/status")
    public ResponseEntity<Reclamacao> atualizarStatusReclamacao(@PathVariable Long id,
                                                                @Valid @RequestBody ReclamacaoRequest request) {
        // Busca a reclamação existente
        Reclamacao reclamacao = reclamacaoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reclamação não encontrada com o ID: " + id));

        // Atualiza apenas o status (Validado pelo DTO, garantindo que o status não é nulo)
        reclamacao.setStatus(request.getStatus());

        Reclamacao atualizada = reclamacaoRepository.save(reclamacao);
        // Retorna 200 OK
        return ResponseEntity.ok(atualizada);
    }

    // Implementação adicional: DELETE /api/reclamacoes/{id}
    // Para cumprir o mínimo de 4 funcionalidades, mas também para mostrar o DELETE.
    // (Endpoint Protegido por Spring Security)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarReclamacao(@PathVariable Long id) {
        if (!reclamacaoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Reclamação não encontrada com o ID: " + id);
        }
        reclamacaoRepository.deleteById(id);
        // Retorna 204 No Content
        return ResponseEntity.noContent().build();
    }
}