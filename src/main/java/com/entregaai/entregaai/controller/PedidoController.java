package com.entregaai.entregaai.controller;

import com.entregaai.entregaai.model.Pedido;
import com.entregaai.entregaai.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository repository;

    // Listar pedidos
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pedidos", repository.findAll());
        return "lista-pedidos";
    }

    // Salvar pedido
    @PostMapping("/salvar")
    public String salvar(Pedido pedido) {
        pedido.setStatus("PENDENTE");
        repository.save(pedido);
        return "redirect:/pedidos";
    }

    // Atualizar Status
    @PostMapping("/atualizar/{id}")
    public String atualizar(@PathVariable Long id, @RequestParam String novoStatus) {
        Pedido pedido = repository.findById(id).orElseThrow();
        pedido.setStatus(novoStatus);
        repository.save(pedido);
        return "redirect:/pedidos";
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

}