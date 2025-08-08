/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senacuc15.Hotel.controller;

import com.senacuc15.Hotel.data.PerfilUsuario;
import com.senacuc15.Hotel.data.QuartoEntity;
import com.senacuc15.Hotel.data.ReservaEntity;
import com.senacuc15.Hotel.data.UsuarioEntity;
import com.senacuc15.Hotel.service.QuartoService;
import com.senacuc15.Hotel.service.ReservaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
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
public class ReservaControllerView {

    @Autowired
    QuartoService quartoService;

    @Autowired
    ReservaService reservaService;

    @PostMapping("/reservar-quarto/{id}")
    public String reservarQuarto(
            @PathVariable("id") Integer quartoId,
            @ModelAttribute("reserva") ReservaEntity reserva,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UsuarioEntity usuario = (UsuarioEntity) session.getAttribute("usuarioLogado");

        if (usuario == null) {
            redirectAttributes.addFlashAttribute("erro", "Você precisa estar logado para reservar.");
            return "redirect:/login";
        }

        QuartoEntity quarto = quartoService.getQuartoId(quartoId);
        if (quarto == null) {
            redirectAttributes.addFlashAttribute("erro", "Quarto não encontrado.");
            return "redirect:/quartos";
        }

        if (reserva.getQuarto().getCapacidade_adultos() > quarto.getCapacidade_adultos() || reserva.getQuarto().getCapacidade_criancas() > quarto.getCapacidade_criancas()) {
            redirectAttributes.addFlashAttribute("erro", "Capacidade do quarto excedida.");
            return "redirect:/ver-quarto/" + quartoId;
        }

        boolean reservado = reservaService.criarReserva(quartoId, usuario, reserva.getData_checkin(), reserva.getData_prev_checkout());
        if (!reservado) {
            redirectAttributes.addFlashAttribute("erro", "Quarto indisponível nesse período.");
            return "redirect:/ver-quarto/" + quartoId;
        }

        redirectAttributes.addFlashAttribute("sucesso", "Reserva feita com sucesso!");
        return "redirect:/";
    }

    //para admin - operador ou hospede
    @GetMapping("/minhas-reservas")
    public String reservasHospede(Model model, HttpSession session) {
        UsuarioEntity usuarioLogado = (UsuarioEntity) session.getAttribute("usuarioLogado");
        if (usuarioLogado == null) {
            model.addAttribute("erro", "Você precisa estar logado para ver suas reservas.");
            return "redirect:/login";
        }

        // Verifica o perfil
        if (usuarioLogado.getPerfil_usuario() == PerfilUsuario.ADMIN || usuarioLogado.getPerfil_usuario() == PerfilUsuario.OPERADOR) {
            model.addAttribute("reservas", reservaService.listarTodasReservas());
        } else {
            model.addAttribute("reservas", reservaService.listarReservasPorHospedeId(usuarioLogado.getId()));
        }

        model.addAttribute("usuarioLogado", usuarioLogado);
        return "reservas";
    }

    @GetMapping("/editar-reserva/{id}")
    public String editarReservaForm(@PathVariable("id") Integer id, Model model, HttpSession session) {
        ReservaEntity reserva = reservaService.getReservaId(id);
        UsuarioEntity usuarioLogado = (UsuarioEntity) session.getAttribute("usuarioLogado");

        model.addAttribute("quarto", reserva.getQuarto());
        model.addAttribute("reserva", reserva);
        model.addAttribute("usuarioLogado", usuarioLogado);
        model.addAttribute("edicao", true);

        return "quartoN";
    }

    @PostMapping("/editar-reserva/{id}")
    public String editarReserva(@PathVariable Integer id,
            @ModelAttribute ReservaEntity reservaAtualizada,
            RedirectAttributes redirect) {

        int adulto = reservaAtualizada.getQuarto().getCapacidade_adultos();
        int crianca = reservaAtualizada.getQuarto().getCapacidade_criancas();

        QuartoEntity quarto = quartoService.getQuartoId(reservaAtualizada.getQuarto().getId());
        if (quarto == null) {
            redirect.addFlashAttribute("erro", "Quarto não encontrado.");
            return "redirect:/minhas-reservas";
        }

        if (adulto > quarto.getCapacidade_adultos() || crianca > quarto.getCapacidade_criancas()) {
            redirect.addFlashAttribute("erro", "Capacidade excedida de pessoas.");
            return "redirect:/minhas-reservas";
        }

        reservaService.editarReserva(id, reservaAtualizada);
        redirect.addFlashAttribute("sucesso", "Reserva atualizada com sucesso!");
        return "redirect:/minhas-reservas";
    }

    @GetMapping("/cancelar-reserva/{id}")
    public String excluirReserva(@PathVariable Integer id, RedirectAttributes redirect) {
        reservaService.deletarReserva(id);
        redirect.addFlashAttribute("sucesso", "Reserva excluída com sucesso!");
        return "redirect:/minhas-reservas";
    }
}
