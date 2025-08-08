/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senacuc15.Hotel.service;

import com.senacuc15.Hotel.data.PerfilUsuario;
import com.senacuc15.Hotel.data.UsuarioEntity;
import com.senacuc15.Hotel.data.UsuarioRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author aulas
 */
@Service
public class UsuarioService {

    @Autowired
    UsuarioRepository usuarioRepository;

    public UsuarioEntity criarUsuario(UsuarioEntity usuario) {
        usuario.setId(null);
        if (usuario.getPerfil_usuario() == null) {
            usuario.setPerfil_usuario(PerfilUsuario.HOSPEDE);
        }
        usuario.setData_cadastro(LocalDate.now());
        usuarioRepository.save(usuario);
        return usuario;
    }

    public UsuarioEntity buscarPorEmailESenha(String email, String senha) {
        return usuarioRepository.findByEmailAndSenha(email, senha);
    }

    //buscar por id
    public UsuarioEntity getUsuarioId(Integer usuarioId) {
        return usuarioRepository.findById(usuarioId).orElseThrow(() -> new RuntimeException("Usuário não encontrado " + usuarioId));
    }

    //buscar por nome
    public List<UsuarioEntity> buscarUsuarioPorNome(String nome) {
        return usuarioRepository.findByNomeContaining(nome);
    }

    //buscar todos
    public List<UsuarioEntity> buscarUsuarios() {
        return usuarioRepository.findAll();
    }

    //adminEdita ou hospedeEdita
    public UsuarioEntity editarUsuario(Integer usuarioId, UsuarioEntity usuarioRequest, UsuarioEntity usuarioLogado) {
        UsuarioEntity usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado."));

        // Admin pode editar tudo
        if (usuarioLogado.getPerfil_usuario() == PerfilUsuario.ADMIN || usuarioLogado.getPerfil_usuario() == PerfilUsuario.OPERADOR) {
            usuario.setPerfil_usuario(usuarioRequest.getPerfil_usuario());
            usuario.setData_cadastro(usuarioRequest.getData_cadastro());
        }

        // Todos podem editar seus próprios dados pessoais
        usuario.setNome(usuarioRequest.getNome());
        usuario.setEndereco(usuarioRequest.getEndereco());
        usuario.setTelefone(usuarioRequest.getTelefone());
        usuario.setEmail(usuarioRequest.getEmail());
        usuario.setSenha(usuarioRequest.getSenha());
        usuario.setPreferencias(usuarioRequest.getPreferencias());

        return usuarioRepository.save(usuario);
    }

    //excluir
    public void deletarUsuario(Integer usuarioId) {
        UsuarioEntity usuario = getUsuarioId(usuarioId);
        usuarioRepository.deleteById(usuario.getId());
    }
}
