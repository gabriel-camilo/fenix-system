package com.fenixsystem.dto;

import com.fenixsystem.domain.enums.PerfilAcesso;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioDTO {

    private String nome;
    private String email;
    private String whatsapp;
    private String senha;
    private PerfilAcesso perfilAcesso;
    private Boolean aceiteTermos;

    public Object getPerfilAcesso() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
