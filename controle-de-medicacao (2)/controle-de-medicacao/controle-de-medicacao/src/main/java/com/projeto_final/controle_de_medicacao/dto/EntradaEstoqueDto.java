package com.projeto_final.controle_de_medicacao.dto;

import java.time.LocalDate;

public record EntradaEstoqueDto(
        LocalDate dataEntradaEstoque,
        Integer quantidade,
        Long idMedicamento,
        Long idFornecedor
) {}
