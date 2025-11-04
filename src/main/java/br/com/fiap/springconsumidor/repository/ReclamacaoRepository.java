package br.com.fiap.springconsumidor.repository;

import br.com.fiap.springconsumidor.model.Reclamacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReclamacaoRepository extends JpaRepository<Reclamacao, Long> {

    /**
     * Endpoint GET /api/reclamacoes (Filtro opcional)
     * Método customizado para buscar reclamações por ID do consumidor.
     */
    List<Reclamacao> findByConsumidorId(String consumidorId);
}
