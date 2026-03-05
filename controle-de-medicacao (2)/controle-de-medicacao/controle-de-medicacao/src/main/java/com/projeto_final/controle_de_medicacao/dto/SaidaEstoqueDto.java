package com.projeto_final.controle_de_medicacao.dto;

import java.time.LocalDate;

public record SaidaEstoqueDto(
        LocalDate dataSaidaEstoque,
        Integer quantidade,
        String destino,
        Long idMedicamento
) {}
