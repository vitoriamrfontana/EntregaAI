package com.entregaai.entregaai.controller;

import com.entregaai.entregaai.model.*;
import com.entregaai.entregaai.repository.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/dono")
public class DonoController {

    @Autowired private RestauranteRepository restauranteRepository;
    @Autowired private ProdutoRepository produtoRepository;
    @Autowired private PedidoRepository pedidoRepository;

    @GetMapping("/painel")
    public String painel(HttpSession session, Model model) {
        Usuario donoLogado = (Usuario) session.getAttribute("usuarioLogado");
        if (donoLogado == null) return "redirect:/login";

        // Aqui buscamos o restaurante que pertence a este dono
        // (Para o MVP, vamos pegar o primeiro restaurante ou buscar por lógica de dono)
        List<Restaurante> lista = restauranteRepository.findAll();
        if (lista.isEmpty()) return "redirect:/dono/novo-restaurante";

        Restaurante meuRestaurante = lista.get(0); // Simplificação para o MVP

        model.addAttribute("restaurante", meuRestaurante);
        model.addAttribute("produtos", produtoRepository.findByRestaurante(meuRestaurante));
        model.addAttribute("pedidos", pedidoRepository.findByRestaurante(meuRestaurante));

        return "dono/painel";
    }

    @PostMapping("/produto/salvar")
    public String salvarProduto(Produto produto, @RequestParam Long restauranteId) {
        Restaurante r = restauranteRepository.findById(restauranteId).orElseThrow();
        produto.setRestaurante(r);
        produtoRepository.save(produto);
        return "redirect:/dono/painel";
    }

    // Tela para o dono cadastrar o restaurante dele pela primeira vez
    @GetMapping("/novo-restaurante")
    public String novoRestaurante() {
        return "dono/cadastro-restaurante";
    }

    // Processa o salvamento do restaurante
    @PostMapping("/restaurante/salvar")
    public String salvarRestaurante(Restaurante restaurante, HttpSession session) {
        restauranteRepository.save(restaurante);
        return "redirect:/dono/painel";
    }

    // Método para Deletar Produto
    @GetMapping("/produto/deletar/{id}")
    public String deletarProduto(@PathVariable Long id) {
        // Buscamos o produto para garantir que ele existe antes de deletar
        Produto produto = produtoRepository.findById(id).orElseThrow();

        // Removemos do banco
        produtoRepository.delete(produto);

        // Redireciona de volta para o painel atualizado
        return "redirect:/dono/painel";
    }

    // 1. Abre a página de edição com os dados atuais do produto
    @GetMapping("/produto/editar/{id}")
    public String editarProduto(@PathVariable Long id, Model model) {
        Produto produto = produtoRepository.findById(id).orElseThrow();
        model.addAttribute("produto", produto);
        // Precisamos passar o ID do restaurante para manter o vínculo no formulário
        model.addAttribute("restauranteId", produto.getRestaurante().getId());
        return "dono/editar-produto";
    }

    // 2. Recebe os dados alterados e salva (O save do Spring serve tanto para criar quanto para atualizar)
    @PostMapping("/produto/atualizar")
    public String atualizarProduto(Produto produto, @RequestParam Long restauranteId) {
        Restaurante r = restauranteRepository.findById(restauranteId).orElseThrow();
        produto.setRestaurante(r);
        produtoRepository.save(produto); // Como o objeto já tem um ID, o Spring faz o UPDATE
        return "redirect:/dono/painel";
    }
    @PostMapping("/pedido/atualizar-status")
    public String atualizarStatusPedido(@RequestParam Long pedidoId, @RequestParam String novoStatus) {
        // Busca o pedido no banco
        Pedido pedido = pedidoRepository.findById(pedidoId).orElseThrow();

        // Atualiza apenas o status
        pedido.setStatus(novoStatus);

        // Salva a alteração
        pedidoRepository.save(pedido);

        // Volta para o painel para ver a mudança
        return "redirect:/dono/painel";
    }
}