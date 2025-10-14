package com.revisao.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.revisao.Entity.Estoque;
import com.revisao.Repository.EstoqueRepository; // Importa o repositório correto

@Service
public class EstoqueService {

    private final EstoqueRepository estoqueRepository; // Usa o repositório de Estoque

    @Autowired
    public EstoqueService(EstoqueRepository estoqueRepository) { // Construtor correto
        this.estoqueRepository = estoqueRepository;
    }

    public List<Estoque> getAllEstoques() { // Método para buscar todos os itens de estoque
        return estoqueRepository.findAll();
    }

    public Estoque getEstoqueById(Long id) { // Método para buscar por ID
        Optional<Estoque> estoque = estoqueRepository.findById(id);
        return estoque.orElse(null);
    }

    public Estoque salvarEstoque(Estoque estoque) { // Método para salvar
        return estoqueRepository.save(estoque);
    }

    public Estoque updateEstoque(Long id, Estoque updatedEstoque) { // Método para atualizar
        Optional<Estoque> existingEstoque = estoqueRepository.findById(id);
        if (existingEstoque.isPresent()) {
            updatedEstoque.setIdEstoque(id); // Usa o setter correto do ID da entidade Estoque
            return estoqueRepository.save(updatedEstoque);
        }
        return null;
    }

    public boolean deleteEstoque(Long id) { // Método para deletar
        Optional<Estoque> existingEstoque = estoqueRepository.findById(id);
        if (existingEstoque.isPresent()) {
            estoqueRepository.deleteById(id);
            return true;
        }
        return false;
    }
}