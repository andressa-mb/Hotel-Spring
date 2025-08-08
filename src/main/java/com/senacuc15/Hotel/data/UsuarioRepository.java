/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senacuc15.Hotel.data;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author aulas
 */
@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Integer> {

    public List<UsuarioEntity> findByNomeContaining(String nome);

    public UsuarioEntity findByEmailAndSenha(String email, String senha);

}
