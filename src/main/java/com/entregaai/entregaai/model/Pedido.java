package com.entregaai.entregaai.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Quem comprou? (Muitos pedidos para um único Cliente)
    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Usuario cliente;

    // De qual restaurante? (Muitos pedidos para um único Restaurante)
    @ManyToOne
    @JoinColumn(name = "restaurante_id")
    private Restaurante restaurante;

    private Double valorTotal;
    private String status; // PENDENTE, PREPARANDO, SAIU_PARA_ENTREGA, ENTREGUE

    private LocalDateTime dataPedido = LocalDateTime.now();

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Usuario getCliente() { return cliente; }
    public void setCliente(Usuario cliente) { this.cliente = cliente; }

    public Restaurante getRestaurante() { return restaurante; }
    public void setRestaurante(Restaurante restaurante) { this.restaurante = restaurante; }

    public Double getValorTotal() { return valorTotal; }
    public void setValorTotal(Double valorTotal) { this.valorTotal = valorTotal; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getDataPedido() { return dataPedido; }
    public void setDataPedido(LocalDateTime dataPedido) { this.dataPedido = dataPedido; }
}