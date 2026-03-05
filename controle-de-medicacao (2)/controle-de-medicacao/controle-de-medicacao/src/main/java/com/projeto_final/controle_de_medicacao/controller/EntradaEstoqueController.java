package com.projeto_final.controle_de_medicacao.controller;

import com.projeto_final.controle_de_medicacao.Services.impl.EntradaEstoqueService;
import com.projeto_final.controle_de_medicacao.dto.EntradaEstoqueDto;
import com.projeto_final.controle_de_medicacao.model.EntradaEstoque;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/entrada")
@io.swagger.v3.oas.annotations.tags.Tag(name = "6. Entrada deEstoque")
public class EntradaEstoqueController {

    @Autowired
    private EntradaEstoqueService entradaEstoqueService;

    @GetMapping
    public ResponseEntity<List<EntradaEstoque>> getAll() {
        return ResponseEntity.ok(entradaEstoqueService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity getById(@PathVariable long idEntradaEstoque) {
        try {
            return ResponseEntity.ok(entradaEstoqueService.getById(idEntradaEstoque));
        }
        catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity save(@RequestBody EntradaEstoqueDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(entradaEstoqueService.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long idEntradaEstoque, @RequestBody EntradaEstoqueDto dto) {
        return ResponseEntity.ok(entradaEstoqueService.update(idEntradaEstoque, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long idEntradaEstoque) {
        entradaEstoqueService.delete(idEntradaEstoque);
        return ResponseEntity.ok("Entrada removida com sucesso");
    }
}