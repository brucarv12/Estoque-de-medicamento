package com.projeto_final.controle_de_medicacao.dto;

import java.util.List;

public record MedicamentoDto(
        String  nome,
        Integer quantidade,
        Double precoUnitario,
        Long idCategoria,
        List<Long> idFornecedor
)  {}
