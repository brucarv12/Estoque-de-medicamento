package com.projeto_final.controle_de_medicacao.Services.impl;

import com.projeto_final.controle_de_medicacao.Services.interfaces.EntradaEstoqueInt;
import com.projeto_final.controle_de_medicacao.dto.EntradaEstoqueDto;
import com.projeto_final.controle_de_medicacao.model.EntradaEstoque;
import com.projeto_final.controle_de_medicacao.model.Fornecedor;
import com.projeto_final.controle_de_medicacao.model.Medicamento;
import com.projeto_final.controle_de_medicacao.repositories.EntradaEstoqueRepository;
import com.projeto_final.controle_de_medicacao.repositories.FornecedorRepository;
import com.projeto_final.controle_de_medicacao.repositories.MedicamentoRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class EntradaEstoqueService implements EntradaEstoqueInt {

    @Autowired
    private EntradaEstoqueRepository entradaRepository;

    @Autowired
    private MedicamentoRepository medicamentoRepository;

    @Autowired
    private FornecedorRepository fornecedorRespository;

    @Override
    public List<EntradaEstoque> getAll() {
        return entradaRepository.findAll();
    }

    @Override
    public EntradaEstoque getById(Long idEntradaEstoque) {
        return entradaRepository.findById(idEntradaEstoque)
                .orElseThrow(() -> new RuntimeException("Entrada não encontrada"));
    }

    @Override
    public EntradaEstoque save(EntradaEstoqueDto dto) {
        EntradaEstoque entrada = new EntradaEstoque();

        entrada.setDataEntradaEstoque(
                dto.dataEntradaEstoque() != null
                        ? dto.dataEntradaEstoque()
                        : LocalDate.now());

                entrada.setQuantidade(dto.quantidade());

                Medicamento medicamento = medicamentoRepository.findById(dto.idMedicamento())
                        .orElseThrow(() -> new RuntimeException("Medicamento não encontrado"));

                Fornecedor fornecedor = fornecedorRespository.findById(dto.idFornecedor())
                        .orElseThrow(() -> new RuntimeException("Fornecedor não encontrado"));

                entrada.setMedicamento(medicamento);
                entrada.setFornecedor(fornecedor);

                medicamentoRepository.save(medicamento);
                return entradaRepository.save(entrada);
    }

    @Override
    public EntradaEstoque update(Long idEntradaEstoque, EntradaEstoqueDto dto) {
        EntradaEstoque entrada = getById(idEntradaEstoque);

        Medicamento medicamento = medicamentoRepository.findById(dto.idMedicamento())
                .orElseThrow(() -> new RuntimeException("Medicamento não encontrado"));

        Fornecedor fornecedor = fornecedorRespository.findById(dto.idFornecedor())
                .orElseThrow(() -> new RuntimeException("Fornecedor não encontrado"));

        int diferenca = dto.quantidade() - entrada.getQuantidade();

        medicamento.setQuantidade(medicamento.getQuantidade() + diferenca);
        medicamentoRepository.save(medicamento);

        BeanUtils.copyProperties(dto, entrada);
        entrada.setMedicamento(medicamento);
        entrada.setFornecedor(fornecedor);

        return entradaRepository.save(entrada);
    }

    @Override
    public void delete(Long idEntradaEstoque) {
        EntradaEstoque entrada = getById(idEntradaEstoque);

        Medicamento medicamento = entrada.getMedicamento();

        medicamento.setQuantidade(medicamento.getQuantidade() - entrada.getQuantidade());
        medicamentoRepository.save(medicamento);
        entradaRepository.delete(entrada);
    }
}
