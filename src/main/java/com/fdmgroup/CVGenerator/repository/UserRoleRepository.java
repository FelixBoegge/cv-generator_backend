package com.fdmgroup.CVGenerator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.UserRole;

public interface UserRoleRepository extends JpaRepository<UserRole, Integer> {
	
	Optional<UserRole> findByRoleName(String roleName);
	
	void deleteByRoleName(String roleName);

	
}
