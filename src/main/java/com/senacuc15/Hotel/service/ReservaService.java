/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senacuc15.Hotel.service;

import com.senacuc15.Hotel.data.QuartoEntity;
import com.senacuc15.Hotel.data.QuartoRepository;
import com.senacuc15.Hotel.data.ReservaEntity;
import com.senacuc15.Hotel.data.ReservaRepository;
import com.senacuc15.Hotel.data.UsuarioEntity;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author aulas
 */
@Service
public class ReservaService {

    @Autowired
    ReservaRepository reservaRepository;

    @Autowired
    private QuartoRepository quartoRepository;

    public boolean criarReserva(Integer quartoId, UsuarioEntity usuario, LocalDate entrada, LocalDate saida) {
        if (!dataDisponivel(quartoId, entrada, saida)) {
            return false;
        }

        QuartoEntity quarto = quartoRepository.findById(quartoId).orElse(null);
        if (quarto == null) {
            return false;
        }

        ReservaEntity reserva = new ReservaEntity();

        reserva.setHospede(usuario);
        reserva.setQuarto(quarto);
        reserva.setData_checkin(entrada);
        reserva.setData_prev_checkout(saida);
        reserva.setStatus(1); // confirmado
        reserva.setDetalhes_pagamento("Dinheiro");

        reservaRepository.save(reserva);
        return true;
    }

    //buscar todos, por Id e por hospedes
    public ReservaEntity getReservaId(Integer reservaId) {
        return reservaRepository.findById(reservaId).orElseThrow(() -> new RuntimeException("Reserva não encontrada " + reservaId));
    }

    public List<ReservaEntity> listarTodasReservas() {
        return reservaRepository.findAll();
    }

    public List<ReservaEntity> listarReservasPorHospedeId(Integer hospedeId) {
        return reservaRepository.findByHospedeId(hospedeId);
    }

    //Editar
    public ReservaEntity editarReserva(Integer reservaId, ReservaEntity reservaRequest) {
        ReservaEntity reserva = getReservaId(reservaId);

        reserva.setData_checkin(reservaRequest.getData_checkin());
        reserva.setData_prev_checkout(reservaRequest.getData_prev_checkout());
        reserva.setData_checkout(reservaRequest.getData_checkout());
        reserva.setStatus(1);
        reserva.setDetalhes_pagamento(reservaRequest.getDetalhes_pagamento());
        reservaRepository.save(reserva);
        return reserva;
    }

    //Excluir
    public void deletarReserva(Integer reservaId) {
        ReservaEntity reserva = getReservaId(reservaId);
        reservaRepository.deleteById(reserva.getId());
    }

    public boolean dataDisponivel(Integer quartoId, LocalDate entrada, LocalDate saida) {
        List<ReservaEntity> conflitos = reservaRepository.findReservasConflitantes(quartoId, entrada, saida);
        return conflitos.isEmpty();
    }

}
