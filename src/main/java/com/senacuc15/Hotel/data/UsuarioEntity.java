/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senacuc15.Hotel.data;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.Data;

/**
 *
 * @author aulas
 */
@Data
@Entity
@Table(name = "Usuarios")
public class UsuarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    private PerfilUsuario perfil_usuario;

    @Size(min = 2, message = "Mínimo de 2 caracteres.")
    @NotNull(message = "Nome obrigatório.")
    private String nome;

    @NotNull(message = "Endereço obrigatório.")
    private String endereco;

    @NotNull(message = "Telefone obrigatório.")
    private String telefone;

    @Email(message = "E-mail inválido")
    private String email;

    @Size(min = 5, max = 12, message = "Mínimo de 6 caracteres.")
    @NotNull(message = "Senha obrigatória.")
    private String senha;

    private String preferencias;

    @Column(name = "data_cadastro")
    private LocalDate data_cadastro;

}
