package com.projeto_final.controle_de_medicacao.controller;

import com.projeto_final.controle_de_medicacao.Services.impl.VinculacaoService;
import com.projeto_final.controle_de_medicacao.model.Fornecedor;
import com.projeto_final.controle_de_medicacao.model.Medicamento;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vinculacoes")
@io.swagger.v3.oas.annotations.tags.Tag(name = "8. Vinculação de medicamentos e fornecedores")
public class VinculacaoController {

    @Autowired
    private VinculacaoService vinculacaoService;

    @GetMapping("/medicamento/{idMedicamento}/fornecedor")
    public ResponseEntity<?> buscarMedicamentoPorFornecedor(@PathVariable Long idMedicamento) {
        try {
            List<Fornecedor> fornecedores = vinculacaoService.buscarFornecedorPorMedicamento(idMedicamento);
            return ResponseEntity.ok(fornecedores);
        }
        catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @GetMapping("/fornecedor/{idFornecedor}/medicamento")
    public ResponseEntity<?> buscarFornecedorPorMedicamento(@PathVariable Long idFornecedor) {
        try {
            List<Medicamento> medicamentos = vinculacaoService.buscarMedicamentoPorFornecedor(idFornecedor);
            return ResponseEntity.ok(medicamentos);
        }
        catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PostMapping("/medicamento/{idMedicamento}/fornecedor/{idFornecedor}")
    public ResponseEntity<?> vincularMedicamentoFornecedor(
            @PathVariable Long idMedicamento,
            @PathVariable Long idFornecedor) {
        try {
            vinculacaoService.vincularMedicamentoFornecedor(idMedicamento, idFornecedor);
            return ResponseEntity.status(HttpStatus.CREATED).body("Vinculação feita com sucesso");
        }
        catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/medicamento/{idMedicamento}/fornecedor/{idFornecedor}")
    public ResponseEntity<?> desvincularMedicamentoFornecedor(@PathVariable Long idMedicamento, @PathVariable Long idFornecedor) {
        try {
            vinculacaoService.desvincularMedicamentoFornecedor(idMedicamento, idFornecedor);
            return ResponseEntity.ok("Desvinculação feita com sucesso");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PutMapping("/medicamento/{idFornecedor}/fornecedor")
    public ResponseEntity<?> atualizarFornecedorDoMedicamento(@PathVariable Long idMedicamento, @RequestBody List<Long> idFornecedor) {
        try {
            vinculacaoService.atualizarFornecedorDoMedicamento(idMedicamento, idFornecedor);
            return ResponseEntity.ok("Fornecedores atualizados com sucesso");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PutMapping("/fornecedor/{idMedicamento}/medicamentos")
    public ResponseEntity<?> atualizarMedicamentoDoFornecedor(@PathVariable Long idFornecedor, @RequestBody List<Long> idMedicamento) {
        try {
            vinculacaoService.atualizarMedicamentoDoFornecedor(idFornecedor, idMedicamento);
            return ResponseEntity.ok("Medicamentos atualizados com sucesso");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}