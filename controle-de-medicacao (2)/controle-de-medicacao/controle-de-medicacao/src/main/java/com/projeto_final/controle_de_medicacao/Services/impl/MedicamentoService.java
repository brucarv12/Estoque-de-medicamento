package com.projeto_final.controle_de_medicacao.Services.impl;

import com.projeto_final.controle_de_medicacao.Services.interfaces.MedicamentoServiceInt;
import com.projeto_final.controle_de_medicacao.dto.MedicamentoDto;
import com.projeto_final.controle_de_medicacao.model.Categoria;
import com.projeto_final.controle_de_medicacao.model.Fornecedor;
import com.projeto_final.controle_de_medicacao.model.Medicamento;
import com.projeto_final.controle_de_medicacao.repositories.CategoriaRepository;
import com.projeto_final.controle_de_medicacao.repositories.FornecedorRepository;
import com.projeto_final.controle_de_medicacao.repositories.MedicamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class MedicamentoService implements MedicamentoServiceInt {

    @Autowired
    private MedicamentoRepository medicamentoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private FornecedorRepository fornecedorRepository;

    @Override
    public List<Medicamento> getAll() {
        return medicamentoRepository.findAll();
    }

    @Override
    public Medicamento getById(Long idMedicamento) {
        return medicamentoRepository.findById(idMedicamento)
                .orElseThrow(() ->  new RuntimeException("Medicamento não encontrado"));
    }

    @Override
    public Medicamento save(MedicamentoDto dto) {
        Medicamento medicamento = new Medicamento();

        medicamento.setNome(dto.nome());
        medicamento.setQuantidade(dto.quantidade());
        medicamento.setPrecoUnitario(dto.precoUnitario());

        Categoria categoria = categoriaRepository.findById(dto.idCategoria())
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));
        medicamento.setCategoria(categoria);

        if (dto.idFornecedor() != null && !dto.idFornecedor().isEmpty()) {
            Set<Fornecedor> fornecedores = dto.idFornecedor().stream()
                    .map(fornecedorId -> fornecedorRepository.findById(fornecedorId)
                            .orElseThrow(() -> new RuntimeException("Fornecedor não encontrado: " + fornecedorId)))
                    .collect(Collectors.toSet());
            medicamento.setFornecedor(fornecedores);
        }
        return medicamentoRepository.save(medicamento);
    }

    @Override
    public Medicamento update(Long idMedicamento, MedicamentoDto dto) {
        Medicamento medicamento =  getById(idMedicamento);

        medicamento.setNome(dto.nome());
        medicamento.setQuantidade(dto.quantidade());
        medicamento.setPrecoUnitario(dto.precoUnitario());

        Categoria categoria = categoriaRepository.findById(dto.idCategoria())
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));
        medicamento.setCategoria(categoria);

        if (dto.idFornecedor() != null && dto.idFornecedor().isEmpty()) {
            Set<Fornecedor> fornecedores = dto.idFornecedor().stream()
                             .map(fornecedorId -> fornecedorRepository.findById(fornecedorId)
                             .orElseThrow(() -> new RuntimeException("Fornecedor não encontrado")))
                            .collect(Collectors.toSet());
            medicamento.setFornecedor(fornecedores);
        }
        return medicamentoRepository.save(medicamento);
    }

    @Override
    public void delete(Long idMedicamento) {
        Medicamento medicamento = getById(idMedicamento);

        if (!medicamento.getFornecedor().isEmpty()) {
            throw new RuntimeException("Não é possível remover medicamento porque existem fornecedores vinculados a ele");
        }
        if (!medicamento.getEntradaEstoque().isEmpty()) {
            throw new RuntimeException("Não é possível remover medicamento porque existem entrada de estoque vinculados a ele");
        }
        if (!medicamento.getSaidaEstoque().isEmpty()) {
            throw new RuntimeException("Não é possível remover medicamento porque existem saidas de estoque vinculadaos a ele");
        }
        medicamentoRepository.delete(medicamento);
    }
}
