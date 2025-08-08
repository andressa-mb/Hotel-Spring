package com.senacuc15.Hotel;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.senacuc15.Hotel.data.PerfilUsuario;
import com.senacuc15.Hotel.data.UsuarioEntity;
import com.senacuc15.Hotel.service.UsuarioService;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class UsuarioTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UsuarioService usuarioService;

    @Autowired
    private ObjectMapper objectMapper;

    private UsuarioEntity mockUsuario(String nome, PerfilUsuario perfil) {
        UsuarioEntity usuario = new UsuarioEntity();
        usuario.setId(1);
        usuario.setNome(nome);
        usuario.setEmail(nome.toLowerCase() + "@email.com");
        usuario.setSenha("123456");
        usuario.setEndereco("Rua Teste");
        usuario.setTelefone("(11) 99999-0000");
        usuario.setPreferencias("Quarto com vista");
        usuario.setData_cadastro(LocalDate.now());
        usuario.setPerfil_usuario(perfil);
        return usuario;
    }

    @Test
    void adicionarUsuarioComoAdmin() throws Exception {
        UsuarioEntity usuarioRequest = mockUsuario("Admin User", PerfilUsuario.ADMIN);
        when(usuarioService.criarUsuario(any(UsuarioEntity.class))).thenReturn(usuarioRequest);

        mockMvc.perform(post("/cadastrar-usuario")
                .param("nome", usuarioRequest.getNome())
                .param("email", usuarioRequest.getEmail())
                .param("senha", usuarioRequest.getSenha())
                .param("telefone", usuarioRequest.getTelefone())
                .param("endereco", usuarioRequest.getEndereco())
                .param("preferencias", usuarioRequest.getPreferencias())
                .param("perfil_usuario", "ADMIN"))
                .andExpect(status().isOk());
    }

    @Test
    void adicionarUsuarioComoHospede() throws Exception {
        UsuarioEntity usuarioRequest = mockUsuario("Hospede User", null);
        UsuarioEntity usuarioSalvo = mockUsuario("Hospede User", PerfilUsuario.HOSPEDE);

        when(usuarioService.criarUsuario(any(UsuarioEntity.class))).thenReturn(usuarioSalvo);

        mockMvc.perform(post("/cadastrar-usuario")
                .param("nome", usuarioRequest.getNome())
                .param("email", usuarioRequest.getEmail())
                .param("senha", usuarioRequest.getSenha())
                .param("telefone", usuarioRequest.getTelefone())
                .param("endereco", usuarioRequest.getEndereco())
                .param("preferencias", usuarioRequest.getPreferencias()))
                .andExpect(status().isOk());
    }

    @Test
    void adicionarUsuarioComoOperador() throws Exception {
        UsuarioEntity usuarioRequest = mockUsuario("Operador User", PerfilUsuario.OPERADOR);
        when(usuarioService.criarUsuario(any(UsuarioEntity.class))).thenReturn(usuarioRequest);

        mockMvc.perform(post("/cadastrar-usuario")
                .param("nome", usuarioRequest.getNome())
                .param("email", usuarioRequest.getEmail())
                .param("senha", usuarioRequest.getSenha())
                .param("telefone", usuarioRequest.getTelefone())
                .param("endereco", usuarioRequest.getEndereco())
                .param("preferencias", usuarioRequest.getPreferencias())
                .param("perfil_usuario", "OPERADOR"))
                .andExpect(status().isOk());
    }

    @Test
    void editarUsuarioComoAdminOuOperador() throws Exception {
        UsuarioEntity admin = mockUsuario("Admin User", PerfilUsuario.ADMIN);
        UsuarioEntity hospede = mockUsuario("Hospede User", PerfilUsuario.HOSPEDE);
        hospede.setId(2);

        when(usuarioService.getUsuarioId(2)).thenReturn(hospede);
        when(usuarioService.editarUsuario(eq(2), any(UsuarioEntity.class), eq(admin)))
                .thenReturn(hospede);
        mockMvc.perform(post("/editar-usuario/2")
                .param("nome", "Hospede Editado")
                .param("email", "editado@email.com")
                .param("perfil_usuario", "OPERADOR"))
                .andExpect(status().is3xxRedirection())
                .andExpect(status().isFound());

    }

    @Test
    void editarUsuarioComoHospede() throws Exception {
        UsuarioEntity hospede = mockUsuario("Hospede User", PerfilUsuario.HOSPEDE);
        when(usuarioService.getUsuarioId(1)).thenReturn(hospede);
        when(usuarioService.editarUsuario(eq(1), any(UsuarioEntity.class), eq(hospede)))
                .thenReturn(hospede);
        mockMvc.perform(post("/editar-usuario/1")
                .param("nome", "Hospede Editado")
                .param("email", "editado@email.com")
                .param("perfil_usuario", "HOSPEDE"))
                .andExpect(status().is3xxRedirection())
                .andExpect(status().isFound());

    }
}
