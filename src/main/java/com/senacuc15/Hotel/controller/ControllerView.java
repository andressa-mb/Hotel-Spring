/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senacuc15.Hotel.controller;

import com.senacuc15.Hotel.data.QuartoEntity;
import com.senacuc15.Hotel.data.UsuarioEntity;
import com.senacuc15.Hotel.service.QuartoService;
import com.senacuc15.Hotel.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author aulas
 */
@Controller
public class ControllerView {

    @Autowired
    UsuarioService usuarioService;

    @Autowired
    private QuartoService quartoService;

    @GetMapping("/")
    public String index(Model model) {
        List<QuartoEntity> todosQuartos = quartoService.listarTodosQuartos();
        List<QuartoEntity> primeirosTres = todosQuartos.stream().limit(3).toList();
        model.addAttribute("quartos", primeirosTres);
        return "index";
    }

    @GetMapping("/sobre-nos")
    public String sobre() {
        return "sobreNos";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String processaLogin(@RequestParam String email, @RequestParam String senha, Model model, HttpSession session) {
        UsuarioEntity usuario = usuarioService.buscarPorEmailESenha(email, senha);
        if (usuario != null) {
            session.setAttribute("usuarioLogado", usuario);
            return "redirect:/";
        } else {
            model.addAttribute("erro", "Usuário ou senha inválidos.");
            return "login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
