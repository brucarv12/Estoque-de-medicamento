package com.projeto_final.controle_de_medicacao.Services.impl;

import com.projeto_final.controle_de_medicacao.Services.interfaces.FornecedorServiceInt;
import com.projeto_final.controle_de_medicacao.dto.FornecedorDto;
import com.projeto_final.controle_de_medicacao.model.Fornecedor;
import com.projeto_final.controle_de_medicacao.model.Medicamento;
import com.projeto_final.controle_de_medicacao.repositories.EntradaEstoqueRepository;
import com.projeto_final.controle_de_medicacao.repositories.FornecedorRepository;
import com.projeto_final.controle_de_medicacao.repositories.MedicamentoRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class FornecedorService implements FornecedorServiceInt {

    @Autowired
    private FornecedorRepository fornecedorRepository;

    @Autowired
    private MedicamentoRepository medicamentoRepository;

    @Autowired
    private EntradaEstoqueRepository entradaEstoqueRepository;

    @Override
    public List<Fornecedor> getAll() {
        return fornecedorRepository.findAll();
    }

    @Override
    public Fornecedor getById(Long idFornecedor) {
        return fornecedorRepository.findById(idFornecedor)
                .orElseThrow(() -> new RuntimeException("Fornecedor não encontrado"));
    }

    @Override
    public Fornecedor save(FornecedorDto dto) {
        Fornecedor fornecedor = new Fornecedor();
        BeanUtils.copyProperties(dto, fornecedor);

        if (dto.idMedicamento() != null && !dto.idMedicamento().isEmpty()) {
            Set<Medicamento> medicamentos = dto.idMedicamento().stream()
                    .map(medicamentoId -> medicamentoRepository.findById(medicamentoId)
                            .orElseThrow(() -> new RuntimeException("Medicamento não encontrado")))
                    .collect(Collectors.toSet());

            fornecedor.setMedicamento(medicamentos);
        }
        return fornecedorRepository.save(fornecedor);
    }

    @Override
    public Fornecedor update(Long idFornecedor, FornecedorDto dto) {
        Fornecedor fornecedor = getById(idFornecedor);

        fornecedor.setNome(dto.nome());
        fornecedor.setTelefone(dto.telefone());
        fornecedor.setEmail(dto.email());
        fornecedor.setLogradouro(dto.logradouro());
        fornecedor.setCnpj(dto.cnpj());

        if (dto.idMedicamento() != null && !dto.idMedicamento().isEmpty()) {
            Set<Medicamento> medicamentos = dto.idMedicamento().stream()
                    .map(medicamentoId -> medicamentoRepository.findById(medicamentoId)
                            .orElseThrow(() -> new RuntimeException("Medicamento não encontrado")))
                    .collect(Collectors.toSet());
            fornecedor.setMedicamento(medicamentos);
        }
        return fornecedorRepository.save(fornecedor);
    }

    @Override
    public void delete(Long idFornecedor) {
        Fornecedor fornecedor = getById(idFornecedor);

        if (!fornecedor.getMedicamento().isEmpty()) {
            throw new RuntimeException("Não é possivel remover fornecedor porque existem medicamentos vinculados a ele");
        }
        if (!fornecedor.getEntradaEstoque().isEmpty()) {
            throw new RuntimeException("Não é possivel remover fornecedor porque existem entradas de estoque vinculados a ele");
        }
        fornecedorRepository.delete(fornecedor);
    }
}
