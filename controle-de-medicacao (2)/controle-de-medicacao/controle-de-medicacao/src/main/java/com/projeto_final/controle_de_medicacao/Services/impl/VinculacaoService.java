package com.projeto_final.controle_de_medicacao.Services.impl;

import com.projeto_final.controle_de_medicacao.Services.interfaces.VinculacaoServiceInt;
import com.projeto_final.controle_de_medicacao.model.Fornecedor;
import com.projeto_final.controle_de_medicacao.model.Medicamento;
import com.projeto_final.controle_de_medicacao.repositories.FornecedorRepository;
import com.projeto_final.controle_de_medicacao.repositories.MedicamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class VinculacaoService implements VinculacaoServiceInt {

    @Autowired
    private MedicamentoRepository medicamentoRepository;

    @Autowired
    private FornecedorRepository fornecedorRepository;

    @Override
    @Transactional
    public void vincularMedicamentoFornecedor(Long idMedicamento, Long idFornecedor) {
        Medicamento medicamento = buscarMedicamentoPorId(idMedicamento);
        Fornecedor fornecedor = buscarFornecedorPorId(idFornecedor);

        if (!medicamento.getFornecedor().contains(fornecedor)) {
            medicamento.getFornecedor().add(fornecedor);
            medicamentoRepository.save(medicamento);
        }
    }

    @Override
    @Transactional
    public void desvincularMedicamentoFornecedor(Long idMedicamento, Long idFornecedor) {
        Medicamento medicamento = buscarMedicamentoPorId(idMedicamento);
        Fornecedor fornecedor = buscarFornecedorPorId(idFornecedor);

        medicamento.getFornecedor().remove(fornecedor);
        medicamentoRepository.save(medicamento);
    }

    @Override
    @Transactional
    public void atualizarFornecedorDoMedicamento(Long idMedicamento, List<Long> idFornecedor) {
        Medicamento medicamento = buscarMedicamentoPorId(idMedicamento);
        Set<Fornecedor> fornecedores = idFornecedor.stream()
                .map(this::buscarFornecedorPorId)
                .collect(Collectors.toSet());

        medicamento.setFornecedor(fornecedores);
        medicamentoRepository.save(medicamento);
    }

    @Override
    @Transactional
    public void atualizarMedicamentoDoFornecedor(Long idFornecedor, List<Long> idMedicamento) {
        Fornecedor fornecedor = buscarFornecedorPorId(idFornecedor);
        Set<Medicamento> medicamentos = idMedicamento.stream()
                .map(this::buscarMedicamentoPorId)
                .collect(Collectors.toSet());

                fornecedor.setMedicamento(medicamentos);
                fornecedorRepository.save(fornecedor);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Fornecedor> buscarFornecedorPorMedicamento(Long idMedicamento) {
        Medicamento medicamento = buscarMedicamentoPorId(idMedicamento);
        return new ArrayList<>(medicamento.getFornecedor());
    }

    @Override
    @Transactional(readOnly = true)
    public List<Medicamento> buscarMedicamentoPorFornecedor(Long idFonecedor) {
        Fornecedor fornecedor = buscarFornecedorPorId(idFonecedor);
        return new ArrayList<>( fornecedor.getMedicamento());
    }

    @Override
    public void vincularMedicamentoFornecedor (Long idMedicamento, List<Long> idFornecedor) {

    }

    @Override
    @Transactional(readOnly = true)
    public List<Medicamento> listarVinculacoes() {
        return medicamentoRepository.findAll();
    }

    private Medicamento buscarMedicamentoPorId(Long id) {
        return medicamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medicamento não encontrado com o numero de identificação: " + id));
    }

    private Fornecedor buscarFornecedorPorId(Long id) {
        return fornecedorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fornecedor não encontrado com o numero de identificação: " + id));
    }
}
