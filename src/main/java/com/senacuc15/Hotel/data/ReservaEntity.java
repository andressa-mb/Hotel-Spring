/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senacuc15.Hotel.data;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.Data;

/**
 *
 * @author aulas
 */
@Data
@Entity
@Table(name = "Reserva")
public class ReservaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "hospede_id", nullable = false)
    private UsuarioEntity hospede;

    @ManyToOne
    @JoinColumn(name = "quarto_id", nullable = false)
    private QuartoEntity quarto;

    @NotNull(message = "Check in obrigatório.")
    private LocalDate data_checkin;

    @NotNull(message = "Previsão de check out obrigatório.")
    private LocalDate data_prev_checkout;

    private LocalDate data_checkout;

    @NotNull(message = "Status obrigatório.")
    private int status; //1-confirmado 2- cancelado 3-pendente

    @NotNull(message = "Detalhes de pagamento é obrigatório.")
    private String detalhes_pagamento; //Dinheiro - cartão de crédito - cartão de débito

}
