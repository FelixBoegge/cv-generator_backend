package com.fdmgroup.CVGenerator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.BusinessCV;

public interface BusinessCVRepository extends JpaRepository<BusinessCV, Integer> {

	Optional<BusinessCV> findByFirstNameAndLastName(String firstName, String lastName);

}
