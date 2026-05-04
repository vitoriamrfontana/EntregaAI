package com.entregaai.entregaai.repository;

import com.entregaai.entregaai.model.Produto;
import com.entregaai.entregaai.model.Restaurante;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    // Busca todos os produtos de um restaurante específico
    List<Produto> findByRestaurante(Restaurante restaurante);
}