/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senacuc15.Hotel.controller;

import com.senacuc15.Hotel.data.PerfilUsuario;
import com.senacuc15.Hotel.data.UsuarioEntity;
import com.senacuc15.Hotel.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 *
 * @author aulas
 */
@Controller
public class UsuarioControllerView {

    @Autowired
    UsuarioService usuarioService;

    @GetMapping("/listarUsuarios")
    public String listarUsuarios(Model model, HttpSession session) {
        UsuarioEntity usuarioLogado = (UsuarioEntity) session.getAttribute("usuarioLogado");
        if (usuarioLogado == null) {
            return "redirect:/login";
        }
        if (usuarioLogado.getPerfil_usuario() == PerfilUsuario.ADMIN || usuarioLogado.getPerfil_usuario() == PerfilUsuario.OPERADOR) {
            List<UsuarioEntity> usuarios = usuarioService.buscarUsuarios();
            model.addAttribute("usuarios", usuarios);
            return "usuarios";
        }
        return "index";
    }

    // Exibe formulário para criar um novo usuário (opcional)
    @GetMapping("/cadastrar-usuario")
    public String mostrarFormularioCriacao(Model model) {
        model.addAttribute("usuario", new UsuarioEntity());
        return "cadastro";
    }

    @PostMapping("/cadastrar-usuario")
    public String salvarUsuario(@Valid @ModelAttribute("usuario") UsuarioEntity usuario, BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao cadastrar usuário.");
            return "cadastro";
        }

        redirectAttributes.addFlashAttribute("sucesso", "Usuário cadastrado com sucesso.");
        usuarioService.criarUsuario(usuario);

        return "login";
    }

    @GetMapping("/editar-usuario/{id}")
    public String editarUsuarioForm(@PathVariable Integer id, Model model, HttpSession session) {
        UsuarioEntity usuarioLogado = (UsuarioEntity) session.getAttribute("usuarioLogado");

        if (usuarioLogado == null) {
            return "redirect:/login";
        }

        if (!usuarioLogado.getId().equals(id)
                && usuarioLogado.getPerfil_usuario() == PerfilUsuario.HOSPEDE) {
            return "redirect:/";
        }

        UsuarioEntity usuario = usuarioService.getUsuarioId(id);
        if (usuario == null) {
            return "redirect:/";
        }

        model.addAttribute("usuarioLogado", usuarioLogado);
        model.addAttribute("usuario", usuario);
        return "editarCadastro";
    }

    @PostMapping("/editar-usuario/{id}")
    public String editarUsuario(@PathVariable Integer id,
            @ModelAttribute UsuarioEntity usuarioAtualizado, HttpSession session, RedirectAttributes redirect) {
        UsuarioEntity usuarioLogado = (UsuarioEntity) session.getAttribute("usuarioLogado");
        usuarioService.editarUsuario(id, usuarioAtualizado, usuarioLogado);
        redirect.addFlashAttribute("sucesso", "Dados atualizados com sucesso.");
        return "redirect:/";
    }

    @GetMapping("/excluir-usuario/{id}")
    public String excluirUsuario(@PathVariable Integer id, RedirectAttributes redirect) {
        try {
            usuarioService.deletarUsuario(id);
            redirect.addFlashAttribute("sucesso", "Usuário excluído com sucesso.");
        } catch (Exception e) {
            redirect.addFlashAttribute("erro", "Não é possível excluir este usuário porque ele está vinculado a uma reserva.");
        }
        return "redirect:/listarUsuarios";
    }
}
