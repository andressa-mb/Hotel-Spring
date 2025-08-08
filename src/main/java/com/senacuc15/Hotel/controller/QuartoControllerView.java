/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senacuc15.Hotel.controller;

import com.senacuc15.Hotel.data.QuartoEntity;
import com.senacuc15.Hotel.data.ReservaEntity;
import com.senacuc15.Hotel.data.UsuarioEntity;
import com.senacuc15.Hotel.service.QuartoService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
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
public class QuartoControllerView {

    @Autowired
    QuartoService quartoService;

    @GetMapping("/quartos")
    public String listarQuartos(Model model, HttpSession session) {
        List<QuartoEntity> quartos = quartoService.listarTodosQuartos();

        model.addAttribute("quartos", quartos);
        return "quartos";
    }

    @GetMapping("/cadastrar-quarto")
    public String mostrarFormularioCriacao(Model model, HttpSession session) {
        UsuarioEntity usuarioLogado = (UsuarioEntity) session.getAttribute("usuarioLogado");
        model.addAttribute("usuarioLogado", usuarioLogado);
        model.addAttribute("edicao", false);
        model.addAttribute("quarto", new QuartoEntity());
        return "quarto";
    }

    @PostMapping("/cadastrar-quarto")
    public String salvarQuarto(@Valid @ModelAttribute("quarto") QuartoEntity quarto, BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao cadastrar quarto.");
            return "redirect:/quartos";
        }

        quartoService.criarQuarto(quarto);
        redirectAttributes.addFlashAttribute("sucesso", "Quarto cadastrado com sucesso.");
        return "redirect:/quartos";
    }

    @GetMapping("/editar-quarto/{id}")
    public String editarQuartoForm(@PathVariable Integer id, Model model, HttpSession session) {
        QuartoEntity quarto = quartoService.getQuartoId(id);
        UsuarioEntity usuarioLogado = (UsuarioEntity) session.getAttribute("usuarioLogado");
        model.addAttribute("edicao", true);
        model.addAttribute("quarto", quarto);
        model.addAttribute("usuarioLogado", usuarioLogado);
        return "quarto";
    }

    @PostMapping("/editar-quarto/{id}")
    public String editarQuarto(@PathVariable Integer id, @ModelAttribute QuartoEntity quartoAtualizado, RedirectAttributes redirect) {
        quartoService.editarQuarto(id, quartoAtualizado);
        redirect.addFlashAttribute("sucesso", "Dados atualizados com sucesso.");
        return "redirect:/quartos";
    }

    @GetMapping("/excluir-quarto/{id}")
    public String excluirQuarto(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            quartoService.deletarQuarto(id);
            redirectAttributes.addFlashAttribute("sucesso", "Quarto excluído com sucesso!");
        } catch (DataIntegrityViolationException ex) {
            redirectAttributes.addFlashAttribute("erro", "Não é possível excluir o quarto. Ele está associado a uma ou mais reservas.");
        }
        return "redirect:/quartos";
    }

    @GetMapping("/ver-quarto/{id}")
    public String reservarQuarto(@PathVariable Integer id, Model model, HttpSession session) {
        model.addAttribute("quarto", quartoService.getQuartoId(id));
        model.addAttribute("usuarioLogado", session.getAttribute("usuarioLogado"));
        model.addAttribute("reserva", new ReservaEntity());
        return "quartoN";
    }
}
