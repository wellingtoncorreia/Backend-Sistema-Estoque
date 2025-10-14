package com.revisao.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "produto") // Nome da tabela em minúsculo e singular
public class Produtos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id") // Mapeia para a coluna 'id_produto'
    private Long id;

    @Column(name = "nome")
    private String nome;
    
    @Column(name = "descricao")
    private String descricao;

    @Column(name = "preco_custo")
    private Double precoCusto; // Usar Double para valores monetários

    @Column(name = "preco_venda")
    private Double precoVenda;

    @Column(name = "estoque_minimo")
    private Double estoqueMinimo;

    @Column(name = "marca")
    private String marca;

    @Column(name = "modelo")
    private String modelo;

    @Column(name = "ano_fabricacao")
    private String anoFabricacao;

    @Column(name = "compatibilidade")
    private String compatibilidade;
}