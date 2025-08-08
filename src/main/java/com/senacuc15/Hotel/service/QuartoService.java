/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senacuc15.Hotel.service;

import com.senacuc15.Hotel.data.QuartoEntity;
import com.senacuc15.Hotel.data.QuartoRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author aulas
 */
@Service
public class QuartoService {

    @Autowired
    QuartoRepository quartoRepository;

    public QuartoEntity criarQuarto(QuartoEntity quarto) {
        quarto.setId(null);
        quartoRepository.save(quarto);
        return quarto;
    }

    //buscar todos, por Id e por hospedes
    public QuartoEntity getQuartoId(Integer quartoId) {
        return quartoRepository.findById(quartoId).orElseThrow(() -> new RuntimeException("Quarto não encontrado " + quartoId));
    }

    public List<QuartoEntity> listarTodosQuartos() {
        return quartoRepository.findAll();
    }

    //Editar
    public QuartoEntity editarQuarto(Integer quartoId, QuartoEntity quartoRequest) {
        QuartoEntity quarto = getQuartoId(quartoId);

        quarto.setNumero(quartoRequest.getNumero());
        quarto.setTipo(quartoRequest.getTipo());
        quarto.setValor_diaria(quartoRequest.getValor_diaria());
        quarto.setCapacidade_adultos(quartoRequest.getCapacidade_adultos());
        quarto.setCapacidade_criancas(quartoRequest.getCapacidade_criancas());
        quarto.setDisponivel(quartoRequest.getDisponivel());
        quarto.setComodidades(quartoRequest.getComodidades());
        quartoRepository.save(quarto);
        return quarto;
    }

    //Buscar quartos com filtro
    public List<QuartoEntity> filtrarQuartos(int adultos, int criancas, int valorMaximo, LocalDate dataCheckin, LocalDate dataCheckout) {
        return quartoRepository.buscarQuartosDisponiveis(adultos, criancas, valorMaximo, dataCheckin, dataCheckout);
    }

    //Excluir
    public void deletarQuarto(Integer quartoId) {
        QuartoEntity quarto = getQuartoId(quartoId);
        quartoRepository.deleteById(quarto.getId());
    }
}
