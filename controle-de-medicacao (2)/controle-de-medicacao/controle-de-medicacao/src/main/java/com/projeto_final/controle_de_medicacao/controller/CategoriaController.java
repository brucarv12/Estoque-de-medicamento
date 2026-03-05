package com.projeto_final.controle_de_medicacao.controller;

import com.projeto_final.controle_de_medicacao.Services.impl.CategoriaService;
import com.projeto_final.controle_de_medicacao.dto.CategoriaDto;
import com.projeto_final.controle_de_medicacao.model.Categoria;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categoria")
@io.swagger.v3.oas.annotations.tags.Tag(name = "3. Categoria")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public ResponseEntity<List<Categoria>> getAll() {
        return ResponseEntity.ok(categoriaService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity getById(@PathVariable Long idCategoria) {
        try {
            return ResponseEntity.ok(categoriaService.getById(idCategoria));
        }
        catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity save(@RequestBody CategoriaDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaService.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable long idCategoria, @RequestBody CategoriaDto dto) {
        try {
            return ResponseEntity.ok(categoriaService.update(idCategoria, dto));
        }
        catch (RuntimeException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable long idCategoria) {
        try {
            categoriaService.delete(idCategoria);
            return ResponseEntity.ok("Categoria removida com sucesso");
        }
        catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

}
