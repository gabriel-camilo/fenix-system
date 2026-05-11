package com.fenixsystem.domain.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fenixsystem.domain.enums.PerfilAcesso;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    public static Object builder() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nome;

    @Column(nullable = false, unique = true, length = 180)
    private String email;

    @Column(nullable = false, unique = true, length = 15)
    private String whatsapp;

    /** Não é serializado na resposta JSON após o cadastro. */
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(nullable = false, length = 255)
    private String senha;

    @Enumerated(EnumType.STRING)
    @Column(name = "perfil_acesso", nullable = false, length = 20)
    private PerfilAcesso perfilAcesso;

    @Column(name = "aceite_termos", nullable = false)
    @Builder.Default
    private boolean aceiteTermos = false;
}
