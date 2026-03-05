package com.projeto_final.controle_de_medicacao.Services.interfaces;

import com.projeto_final.controle_de_medicacao.dto.CategoriaDto;
import com.projeto_final.controle_de_medicacao.model.Categoria;

import java.util.List;

public interface CategoriaServiceInt {

    List<Categoria> getAll();
    Categoria getById(Long idCategoria);
    Categoria save(CategoriaDto dto);
    Categoria update(Long idCategoria, CategoriaDto dto);
    void delete(Long idCategoria);
}
