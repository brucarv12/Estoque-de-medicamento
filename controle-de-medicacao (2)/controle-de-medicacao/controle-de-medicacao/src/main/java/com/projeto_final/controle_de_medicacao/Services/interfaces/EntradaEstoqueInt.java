package com.projeto_final.controle_de_medicacao.Services.interfaces;

import com.projeto_final.controle_de_medicacao.dto.EntradaEstoqueDto;
import com.projeto_final.controle_de_medicacao.model.EntradaEstoque;

import java.util.List;

public interface EntradaEstoqueInt {

    List<EntradaEstoque> getAll();
    EntradaEstoque getById(Long idEntradaEstoque);
    EntradaEstoque save(EntradaEstoqueDto dto);
    EntradaEstoque update(Long idEntradaEstoque, EntradaEstoqueDto dto);
    void delete(Long idEntradaEstoque);
}
