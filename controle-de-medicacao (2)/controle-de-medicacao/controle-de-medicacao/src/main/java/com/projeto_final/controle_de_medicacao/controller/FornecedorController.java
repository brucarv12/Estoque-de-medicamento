package com.projeto_final.controle_de_medicacao.controller;

import com.projeto_final.controle_de_medicacao.Services.impl.FornecedorService;
import com.projeto_final.controle_de_medicacao.dto.FornecedorDto;
import com.projeto_final.controle_de_medicacao.model.Fornecedor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fornecedor")
@io.swagger.v3.oas.annotations.tags.Tag(name = "2. Fornecedor")
public class FornecedorController {

    @Autowired
    private FornecedorService fornecedorService;

    @GetMapping
    public ResponseEntity<List<Fornecedor>> getAll() {
        return ResponseEntity.ok(fornecedorService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long idFornecedor) {
        try {
            return ResponseEntity.ok(fornecedorService.getById(idFornecedor));
        }
        catch (RuntimeException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody FornecedorDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(fornecedorService.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long idFornecedor, @RequestBody FornecedorDto dto) {
        return ResponseEntity.ok(fornecedorService.update(idFornecedor, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long idFornecedor) {
        fornecedorService.delete(idFornecedor);
        return ResponseEntity.ok("Fornecedor deletado com sucesso");
    }
}
