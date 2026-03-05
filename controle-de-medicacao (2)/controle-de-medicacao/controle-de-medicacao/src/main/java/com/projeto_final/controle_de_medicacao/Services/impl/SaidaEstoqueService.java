package com.projeto_final.controle_de_medicacao.Services.impl;

import com.projeto_final.controle_de_medicacao.Services.interfaces.SaidaEstoqueServiceInt;
import com.projeto_final.controle_de_medicacao.dto.SaidaEstoqueDto;
import com.projeto_final.controle_de_medicacao.model.Medicamento;
import com.projeto_final.controle_de_medicacao.model.SaidaEstoque;
import com.projeto_final.controle_de_medicacao.repositories.MedicamentoRepository;
import com.projeto_final.controle_de_medicacao.repositories.SaidaEstoqueRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SaidaEstoqueService implements SaidaEstoqueServiceInt {

    @Autowired
    private SaidaEstoqueRepository saidaRepository;

    @Autowired
    private MedicamentoRepository medicamentoRepository;

    @Override
    public List<SaidaEstoque> getAll() {
        return saidaRepository.findAll();
    }

    @Override
    public SaidaEstoque getById(Long idSaidaEstoque) {
        return saidaRepository.findById(idSaidaEstoque)
                .orElseThrow(() -> new RuntimeException("Saída não encontrada"));
    }

    @Override
    public SaidaEstoque save(SaidaEstoqueDto dto) {
        SaidaEstoque saida = new SaidaEstoque();

        saida.setDataSaidaEstoque(
                dto.dataSaidaEstoque()
                        != null ? dto.dataSaidaEstoque()
                        : LocalDate.now());

        saida.setQuantidade(dto.quantidade());

        Medicamento medicamento = medicamentoRepository.findById(dto.idMedicamento())
                .orElseThrow(() -> new RuntimeException("Medicamento não encontrado"));

        saida.setMedicamento(medicamento);

        medicamentoRepository.save(medicamento);
        return saidaRepository.save(saida);
    }

    @Override
    public SaidaEstoque update(Long idSaidaEstoque, SaidaEstoqueDto dto) {
        SaidaEstoque saida = getById(idSaidaEstoque);

        Medicamento medicamento = medicamentoRepository.findById(dto.idMedicamento())
                .orElseThrow(() -> new RuntimeException("Medicamento não encontrado"));

        int diferenca = dto.quantidade() - saida.getQuantidade();

        medicamento.setQuantidade(medicamento.getQuantidade() - diferenca);
        medicamentoRepository.save(medicamento);

        BeanUtils.copyProperties(dto, saida);
        saida.setMedicamento(medicamento);

        return saidaRepository.save(saida);
    }

    @Override
    public void delete(Long idSaidaEstoque) {
        SaidaEstoque saida = getById(idSaidaEstoque);

        Medicamento medicamento = saida.getMedicamento();

        medicamento.setQuantidade(medicamento.getQuantidade() - saida.getQuantidade());
        medicamentoRepository.save(medicamento);
        saidaRepository.delete(saida);
    }
}
