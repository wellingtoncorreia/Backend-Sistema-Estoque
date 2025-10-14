package com.revisao.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.revisao.Entity.Produtos;

public interface ProdutosRepository extends JpaRepository <Produtos, Long>{

}
