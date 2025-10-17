package com.hcl.sprbootdemo.repository;

import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;

import com.hcl.sprbootdemo.entity.AppRole;
import com.hcl.sprbootdemo.entity.Users;

public interface UsersRepository extends JpaRepository<Users, Long>{
	
	public Optional<Users> findByUserName(String username);

	public boolean existsByUserName(String username);

	public boolean existsByEmail(String email);

	public Optional<AppRole> findByRoles(AppRole role);

	
}
