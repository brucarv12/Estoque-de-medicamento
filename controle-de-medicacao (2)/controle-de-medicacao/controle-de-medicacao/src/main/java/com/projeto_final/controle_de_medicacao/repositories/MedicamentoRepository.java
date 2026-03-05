package com.projeto_final.controle_de_medicacao.repositories;

import com.projeto_final.controle_de_medicacao.model.Medicamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicamentoRepository  extends JpaRepository<Medicamento,  Long> {
}
