package com.projeto_final.controle_de_medicacao.Services.interfaces;

import com.projeto_final.controle_de_medicacao.model.Fornecedor;
import com.projeto_final.controle_de_medicacao.model.Medicamento;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface VinculacaoServiceInt {
    List<Medicamento> listarVinculacoes();
    List<Fornecedor> buscarFornecedorPorMedicamento(Long idMedicamento);
    List<Medicamento> buscarMedicamentoPorFornecedor(Long idFornecedor);
    void vincularMedicamentoFornecedor(Long idMedicamento, List<Long> idFornecedor);
    void desvincularMedicamentoFornecedor(Long idMedicamento, Long idFornecedor);
    void atualizarFornecedorDoMedicamento(Long idMedicamento, List<Long> idFornecedor);
    void atualizarMedicamentoDoFornecedor(Long idFornecedor, List<Long> idMedicamento);

    @Transactional
    void vincularMedicamentoFornecedor(Long idMedicamento, Long idFornecedor);
}
