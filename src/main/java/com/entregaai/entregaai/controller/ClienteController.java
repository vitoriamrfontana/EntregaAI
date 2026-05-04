package com.entregaai.entregaai.controller;

import com.entregaai.entregaai.model.Pedido;
import com.entregaai.entregaai.model.Restaurante;
import com.entregaai.entregaai.model.Usuario;
import com.entregaai.entregaai.repository.PedidoRepository;
import com.entregaai.entregaai.repository.RestauranteRepository;
import com.entregaai.entregaai.repository.ProdutoRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private RestauranteRepository restauranteRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    // Tela Principal: Lista todos os restaurantes
    @GetMapping("/home")
    public String home(Model model) {
        model.addAttribute("restaurantes", restauranteRepository.findAll());
        return "cliente/home";
    }

    // Tela do Cardápio: Mostra os produtos de um restaurante específico
    @GetMapping("/restaurante/{id}")
    public String verCardapio(@PathVariable Long id, Model model) {
        Restaurante restaurante = restauranteRepository.findById(id).orElseThrow();
        model.addAttribute("restaurante", restaurante);
        model.addAttribute("produtos", produtoRepository.findByRestaurante(restaurante));
        return "cliente/cardapio";
    }

    @PostMapping("/fazer-pedido")
    public String fazerPedido(@RequestParam Long restauranteId,
                              @RequestParam Double valorTotal,
                              HttpSession session) {

        // Pegamos o usuário que está logado na sessão
        Usuario clienteLogado = (Usuario) session.getAttribute("usuarioLogado");

        if (clienteLogado == null) {
            return "redirect:/login";
        }

        Restaurante restaurante = restauranteRepository.findById(restauranteId).orElseThrow();

        // Criamos o objeto Pedido
        Pedido novoPedido = new Pedido();
        novoPedido.setCliente(clienteLogado);
        novoPedido.setRestaurante(restaurante);
        novoPedido.setValorTotal(valorTotal);
        novoPedido.setStatus("PENDENTE");

        // Salvamos no banco (importante ter o PedidoRepository injetado aqui)
        pedidoRepository.save(novoPedido);

        return "redirect:/cliente/meus-pedidos";
    }

    @GetMapping("/meus-pedidos")
    public String meusPedidos(HttpSession session, Model model) {
        Usuario clienteLogado = (Usuario) session.getAttribute("usuarioLogado");
        if (clienteLogado == null) return "redirect:/login";

        // Busca apenas os pedidos realizados por ESSE cliente
        List<Pedido> pedidosDoCliente = pedidoRepository.findByCliente(clienteLogado);
        model.addAttribute("pedidos", pedidosDoCliente);

        return "cliente/meus-pedidos";
    }
}