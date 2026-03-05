package com.projeto_final.controle_de_medicacao.dto;

import com.projeto_final.controle_de_medicacao.model.User.UserRole;

public record RegistroDto(
        String email,
        String password,
        UserRole role
) {}
