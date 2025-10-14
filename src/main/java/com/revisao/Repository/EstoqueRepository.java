package com.revisao.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.revisao.Entity.Estoque;

public interface EstoqueRepository extends JpaRepository <Estoque, Long>{

}
