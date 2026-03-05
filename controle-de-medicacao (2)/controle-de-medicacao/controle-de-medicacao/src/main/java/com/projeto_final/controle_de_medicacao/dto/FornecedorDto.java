package com.projeto_final.controle_de_medicacao.dto;

import java.util.Set;

public record FornecedorDto(
         String nome,
         String telefone,
         String email,
         String cnpj,
         String logradouro,
         Set<Long> idMedicamento
) {}
