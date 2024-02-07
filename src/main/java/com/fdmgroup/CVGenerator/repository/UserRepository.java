package com.fdmgroup.CVGenerator.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.User;
import com.fdmgroup.CVGenerator.model.UserRole;

public interface UserRepository extends JpaRepository<User, Integer>{
	
	List<User> findByFirstNameAndLastName(String firstName, String lastName);
	
	Optional<User> findByEmail(String email);
	
	List<User> findByRole(Optional<UserRole> optional);
	
	void deleteByEmail(String email);
}
