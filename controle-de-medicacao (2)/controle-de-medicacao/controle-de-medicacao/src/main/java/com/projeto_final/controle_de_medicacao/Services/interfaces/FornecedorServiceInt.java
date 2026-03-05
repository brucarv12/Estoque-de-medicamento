package com.projeto_final.controle_de_medicacao.Services.interfaces;

import com.projeto_final.controle_de_medicacao.dto.FornecedorDto;
import com.projeto_final.controle_de_medicacao.model.Fornecedor;

import java.util.List;

public interface FornecedorServiceInt {
    List<Fornecedor> getAll();
    Fornecedor getById(Long idFornecedor);
    Fornecedor save(FornecedorDto dto);
    Fornecedor update(Long idFornecedor, FornecedorDto dto);
    void delete(Long idFornecedor);
}
