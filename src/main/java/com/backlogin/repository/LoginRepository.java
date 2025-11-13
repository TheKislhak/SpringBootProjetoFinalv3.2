package com.backlogin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.backlogin.entities.Login;

public interface LoginRepository extends JpaRepository<Login, Long>{
	
	Login findByName(String name);
}
