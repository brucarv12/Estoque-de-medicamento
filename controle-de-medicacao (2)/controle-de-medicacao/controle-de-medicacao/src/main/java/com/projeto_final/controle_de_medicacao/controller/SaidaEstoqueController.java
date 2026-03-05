package com.projeto_final.controle_de_medicacao.controller;

import com.projeto_final.controle_de_medicacao.Services.impl.SaidaEstoqueService;
import com.projeto_final.controle_de_medicacao.dto.SaidaEstoqueDto;
import com.projeto_final.controle_de_medicacao.model.SaidaEstoque;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/saida")
@io.swagger.v3.oas.annotations.tags.Tag(name = "7. Saida de Estoque")
public class SaidaEstoqueController {

    @Autowired
    private SaidaEstoqueService saidaEstoqueService;

    @GetMapping
    public ResponseEntity<List<SaidaEstoque>> getAll() {
        return ResponseEntity.ok(saidaEstoqueService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long idSaidaEstoque) {
        try {
            return ResponseEntity.ok(saidaEstoqueService.getById(idSaidaEstoque));
        }
        catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody SaidaEstoqueDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(saidaEstoqueService.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long idSaidaEstoque, @RequestBody SaidaEstoqueDto dto) {
        return ResponseEntity.ok(saidaEstoqueService.update(idSaidaEstoque, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long idSaidaEstoque) {
        saidaEstoqueService.delete(idSaidaEstoque);
        return ResponseEntity.ok("Saida removida com sucesso");
    }
}
