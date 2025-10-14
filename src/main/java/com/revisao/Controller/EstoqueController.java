package com.revisao.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.revisao.Entity.Estoque; // 1. Importa a entidade correta
import com.revisao.Service.EstoqueService; // 2. Importa o serviço correto

import jakarta.validation.Valid;

@RestController
@RequestMapping("/estoque") // O endpoint base está correto
public class EstoqueController {

    private final EstoqueService estoqueService; // 3. Injeta o EstoqueService

    @Autowired
    public EstoqueController(EstoqueService estoqueService) { // 4. Corrige o construtor
        this.estoqueService = estoqueService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estoque> getEstoqueById(@PathVariable Long id) { // 5. Usa a entidade Estoque
        Estoque estoque = estoqueService.getEstoqueById(id);
        if (estoque != null) {
            return ResponseEntity.ok(estoque);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/")
    public ResponseEntity<List<Estoque>> getAllEstoques() { // 6. Renomeia e ajusta o método
        List<Estoque> estoques = estoqueService.getAllEstoques();
        return ResponseEntity.ok(estoques);
    }

    @PostMapping("/")
    public ResponseEntity<Estoque> criarEstoque(@RequestBody @Valid Estoque estoque) {
        Estoque novoEstoque = estoqueService.salvarEstoque(estoque);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoEstoque);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estoque> updateEstoque(@PathVariable Long id, @RequestBody @Valid Estoque estoque) {
        Estoque updatedEstoque = estoqueService.updateEstoque(id, estoque);
        if (updatedEstoque != null) {
            return ResponseEntity.ok(updatedEstoque);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEstoque(@PathVariable Long id) { // 7. Melhora o tipo de retorno para DELETE
        boolean deleted = estoqueService.deleteEstoque(id);
        if (deleted) {
            return ResponseEntity.noContent().build(); // Retorna 204 No Content, que é o padrão
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}