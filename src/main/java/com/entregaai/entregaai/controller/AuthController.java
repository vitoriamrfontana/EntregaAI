package com.entregaai.entregaai.controller;

import com.entregaai.entregaai.model.Usuario;
import com.entregaai.entregaai.repository.UsuarioRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Tela de Login
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Processar o Login
    @PostMapping("/logar")
    public String logar(@RequestParam String email, @RequestParam String senha, HttpSession session, Model model) {
        Usuario usuario = usuarioRepository.findByEmail(email).orElse(null);

        if (usuario != null && usuario.getSenha().equals(senha)) {
            session.setAttribute("usuarioLogado", usuario);

            // Redireciona dependendo do tipo
            if ("DONO".equals(usuario.getTipo())) {
                return "redirect:/dono/painel";
            } else {
                return "redirect:/cliente/home";
            }
        }

        model.addAttribute("erro", "E-mail ou senha inválidos!");
        return "login";
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}