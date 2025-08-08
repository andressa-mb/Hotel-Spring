/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senacuc15.Hotel.controller;

import com.senacuc15.Hotel.data.LoginRequest;
import com.senacuc15.Hotel.data.UsuarioEntity;
import com.senacuc15.Hotel.data.UsuarioRepository;
import com.senacuc15.Hotel.service.UsuarioService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author aulas
 */
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    UsuarioService usuarioService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        UsuarioEntity usuario = usuarioRepository.findByEmailAndSenha(loginRequest.getEmail(), loginRequest.getSenha());
        if (usuario != null) {
            return ResponseEntity.ok(usuario);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciais inválidas");
        }
    }

    @GetMapping("/listar")
    public ResponseEntity<List> getUsuarios() {
        List<UsuarioEntity> usuarios = usuarioService.buscarUsuarios();
        return new ResponseEntity<>(usuarios, HttpStatus.OK);
    }

    @GetMapping("/buscar/{id}")
    public ResponseEntity<UsuarioEntity> getUsuarioId(@PathVariable Integer id) {
        UsuarioEntity usuario = usuarioService.getUsuarioId(id);
        return new ResponseEntity<>(usuario, HttpStatus.OK);
    }

    @GetMapping("/pesquisa/{nome}")
    public ResponseEntity<List<UsuarioEntity>> getUsuarioPorNome(@PathVariable String nome) {
        return new ResponseEntity<>(usuarioService.buscarUsuarioPorNome(nome), HttpStatus.OK);
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<UsuarioEntity> criarUsuario(@Valid @RequestBody UsuarioEntity usuario) {
        var novoUser = usuarioService.criarUsuario(usuario);
        return new ResponseEntity<>(novoUser, HttpStatus.CREATED);
    }

    private UsuarioEntity getUsuarioLogado() {
        return usuarioRepository.findById(1)
                .orElseThrow(() -> new RuntimeException("Usuário logado não encontrado"));
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<UsuarioEntity> editarUsuario(
            @PathVariable Integer id,
            @RequestBody UsuarioEntity usuarioRequest
    ) {
        UsuarioEntity usuarioLogado = getUsuarioLogado();
        UsuarioEntity atualizado = usuarioService.editarUsuario(id, usuarioRequest, usuarioLogado);
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity deletarUsuario(@PathVariable Integer id) {
        usuarioService.deletarUsuario(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
