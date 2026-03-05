package com.projeto_final.controle_de_medicacao.Services.interfaces;

import com.projeto_final.controle_de_medicacao.dto.SaidaEstoqueDto;
import com.projeto_final.controle_de_medicacao.model.SaidaEstoque;

import java.util.List;

public interface SaidaEstoqueServiceInt {
    List<SaidaEstoque> getAll();
    SaidaEstoque getById(Long idSaidaEstoque);
    SaidaEstoque save(SaidaEstoqueDto dto);
    SaidaEstoque update(Long idSaidaEstoque, SaidaEstoqueDto dto);
    void delete(Long idSaidaEstoque);
}
