package com.projeto_final.controle_de_medicacao.Services.impl;

import com.projeto_final.controle_de_medicacao.Services.interfaces.CategoriaServiceInt;
import com.projeto_final.controle_de_medicacao.dto.CategoriaDto;
import com.projeto_final.controle_de_medicacao.model.Categoria;
import com.projeto_final.controle_de_medicacao.repositories.CategoriaRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService implements CategoriaServiceInt {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Override
    public List<Categoria> getAll(){
        return categoriaRepository.findAll();
    }

    @Override
    public Categoria getById(Long idCategoria) {
        return categoriaRepository.findById(idCategoria)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));
    }

    @Override
    public Categoria save(CategoriaDto dto) {
        Categoria categoria = new Categoria();
        BeanUtils.copyProperties(dto, categoria);
        return categoriaRepository.save(categoria);
    }

    @Override
    public Categoria update(Long idCategoria, CategoriaDto dto) {
        Categoria categoria = getById(idCategoria);
        BeanUtils.copyProperties(dto, categoria);
        return categoriaRepository.save(categoria);
    }

    @Override
    public void delete(Long idCategoria) {
        Categoria categoria = getById(idCategoria);

        if (!categoria.getMedicamento().isEmpty()) {
            throw new RuntimeException("Não foi possível remover categoria, pois há medicamentos vinculados a elas");
        }
        categoriaRepository.delete(categoria);
    }
}
