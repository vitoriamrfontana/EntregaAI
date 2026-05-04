package com.entregaai.entregaai.controller;

import com.entregaai.entregaai.model.Usuario;
import com.entregaai.entregaai.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;

@Controller
public class CadastroController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Abre a tela de cadastro
    @GetMapping("/registrar")
    public String exibirFormularioCadastro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registrar";
    }

    // Processa os dados do formulário
    @PostMapping("/registrar/salvar")
    public String salvarNovoUsuario(Usuario usuario, Model model) {
        // Verifica se o e-mail já existe
        if (usuarioRepository.findByEmail(usuario.getEmail()).isPresent()) {
            model.addAttribute("erro", "Este e-mail já está cadastrado!");
            return "registrar";
        }

        usuarioRepository.save(usuario);
        return "redirect:/login?sucesso=true";
    }
}