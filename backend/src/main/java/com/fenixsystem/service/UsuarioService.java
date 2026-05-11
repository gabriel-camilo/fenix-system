package com.fenixsystem.service;

import com.fenixsystem.domain.entity.Usuario;
import com.fenixsystem.domain.enums.PerfilAcesso;
import com.fenixsystem.dto.UsuarioDTO;
import com.fenixsystem.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * Método para buscar todos os usuários cadastrados
     */
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    /**
     * Método para cadastrar um novo usuário
     */
    @Transactional
    public Usuario cadastrarUsuario(UsuarioDTO dto) {
        // Define o perfil padrão como CLIENTE se não for enviado no DTO
        PerfilAcesso perfil = dto.getPerfilAcesso() != null ? dto.getPerfilAcesso() : PerfilAcesso.CLIENTE;

        // Garante que o aceite de termos seja booleano
        boolean aceite = Boolean.TRUE.equals(dto.getAceiteTermos());

        Usuario usuario = Usuario.builder()
                .nome(dto.getNome())
                .email(dto.getEmail())
                .whatsapp(dto.getWhatsapp())
                .senha(passwordEncoder.encode(dto.getSenha())) // Criptografa a senha antes de salvar
                .perfilAcesso(perfil)
                .aceiteTermos(aceite)
                .build();

        return usuarioRepository.save(usuario);
    }
}