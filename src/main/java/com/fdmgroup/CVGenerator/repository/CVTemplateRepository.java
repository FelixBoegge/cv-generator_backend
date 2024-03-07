package com.fdmgroup.CVGenerator.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.CVTemplate;
import com.fdmgroup.CVGenerator.model.Location;
import com.fdmgroup.CVGenerator.model.Stream;
import com.fdmgroup.CVGenerator.model.User;

public interface CVTemplateRepository extends JpaRepository<CVTemplate, Integer> {
	
//	Optional<CVTemplate> findByFirstNameAndLastName(String firstName, String lastName);
	
	List<CVTemplate> findByUser(User user);
	
	Optional<CVTemplate> findByLocationAndStream(Location location, Stream stream);

}
