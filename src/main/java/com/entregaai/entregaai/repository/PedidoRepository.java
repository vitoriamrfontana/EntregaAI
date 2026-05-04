package com.entregaai.entregaai.repository;

import com.entregaai.entregaai.model.Pedido;
import com.entregaai.entregaai.model.Restaurante;
import com.entregaai.entregaai.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByRestaurante(Restaurante restaurante);
    List<Pedido> findByCliente(Usuario cliente);
}
