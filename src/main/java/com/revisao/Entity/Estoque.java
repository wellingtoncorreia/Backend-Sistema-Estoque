package com.revisao.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "estoque")
public class Estoque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_estoque")
    private Long idEstoque;
    
    @Column(name = "localizacao")
    private String localizacao;
    
    @Column(name = "quantidade")
    private Integer quantidade;
    
    // Relacionamento: Muitos Estoques para Um Produto
    // Esta é a dona do relacionamento e contém a chave estrangeira.
    @ManyToOne
    @JoinColumn(name = "idProduto", nullable = false) // Mapeia a coluna da chave estrangeira
    private Produtos produto;
}