package com.revisao.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.revisao.Entity.Login;

public interface LoginRepository extends JpaRepository<Login, Long>{
	Login findByUsername(String username);
}
