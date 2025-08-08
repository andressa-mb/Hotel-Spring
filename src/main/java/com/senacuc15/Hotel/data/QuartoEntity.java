/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senacuc15.Hotel.data;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 *
 * @author aulas
 */
@Data
@Entity
@Table(name = "Quartos")
public class QuartoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Número obrigatório.")
    private int numero;

    @Size(min = 2, message = "Mínimo de 2 caracteres.")
    @NotNull(message = "Tipo obrigatório.")
    private String tipo;

    private Boolean disponivel;

    @NotNull(message = "Valor da diária é obrigatório.")
    private float valor_diaria;

    @Min(value = 1, message = "Quantidade mínima 1.")
    @Max(value = 4, message = "Quantidade máxima 4.")
    private int capacidade_adultos;

    private int capacidade_criancas;

    private String comodidades;

}
