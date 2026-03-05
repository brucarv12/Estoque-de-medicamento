package com.projeto_final.controle_de_medicacao.Services.interfaces;

import com.projeto_final.controle_de_medicacao.dto.MedicamentoDto;
import com.projeto_final.controle_de_medicacao.model.Medicamento;

import java.util.List;

public interface MedicamentoServiceInt {
    List<Medicamento> getAll();
    Medicamento getById(Long idMedicamento);
    Medicamento save(MedicamentoDto dto);
    Medicamento update(Long idMedicamento, MedicamentoDto dto);
    void delete(Long idMedicamento);
}
