package com.projeto_final.controle_de_medicacao.controller;

import com.projeto_final.controle_de_medicacao.Services.impl.MedicamentoService;
import com.projeto_final.controle_de_medicacao.dto.MedicamentoDto;
import com.projeto_final.controle_de_medicacao.model.Medicamento;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicamento")
@io.swagger.v3.oas.annotations.tags.Tag(name = "4. Medicamento")
public class MedicamentoController {

    @Autowired
    private MedicamentoService medicamentoService;

    @GetMapping
    public ResponseEntity<List<Medicamento>> getAll() {
        return ResponseEntity.ok(medicamentoService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(Long idMedicamento) {
        try {
            return ResponseEntity.ok(medicamentoService.getById(idMedicamento));
        }
        catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody MedicamentoDto dto) {
        return ResponseEntity.ok(medicamentoService.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody MedicamentoDto dto) {
        return ResponseEntity.ok(medicamentoService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long idMedicamento) {
        medicamentoService.delete(idMedicamento);
        return ResponseEntity.ok("Medicamento deletado com sucesso");
    }
}