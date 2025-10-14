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

import com.revisao.Entity.Produtos;
import com.revisao.Service.ProdutosService;

import jakarta.validation.Valid;

@RestController
	@RequestMapping("/produtos")
	public class ProdutosController {

		private final ProdutosService produtosService;

		@Autowired
		public ProdutosController(ProdutosService produtosService) {
			this.produtosService = produtosService;
		}

		@GetMapping("/{id}")
		public ResponseEntity<Produtos> getProdutosById(@PathVariable Long id) {
			Produtos produtos = produtosService.getProdutosById(id);
			if (produtos != null) {
				return ResponseEntity.ok(produtos);
			} else {
				return ResponseEntity.notFound().build();
			}
		}

		@GetMapping("/")
		public ResponseEntity<List<Produtos>> getAllProdutos() {
			List<Produtos> produtos = produtosService.getAllProdutos();
			return ResponseEntity.ok(produtos);
		}

		@PostMapping("/")
		public ResponseEntity<Produtos> criarProdutos(@RequestBody @Valid Produtos produtos) {
			Produtos criarProdutos = produtosService.salvarProdutos(produtos);
			return ResponseEntity.status(HttpStatus.CREATED).body(criarProdutos);
		}

		@PutMapping("/{id}")
		public ResponseEntity<Produtos> updateProdutos(@PathVariable Long id, @RequestBody @Valid Produtos produtos) {
			Produtos updatedProdutos = produtosService.updateProdutos(id, produtos);
			if (updatedProdutos != null) {
				return ResponseEntity.ok(updatedProdutos);
			} else {
				return ResponseEntity.notFound().build();
			}
		}

		@DeleteMapping("/{id}")
		public ResponseEntity<Produtos> deleteProdutos(@PathVariable Long id) {
			boolean deleted = produtosService.deleteProdutos(id);
			if (deleted) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); 
			} else {
				return ResponseEntity.notFound().build();
			}
		}
	}

