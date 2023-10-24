package com.fdmgroup.CVGenerator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.TechnicalCV;

public interface TechnicalCVRepository extends JpaRepository<TechnicalCV, Integer> {

	Optional<TechnicalCV> findByFirstNameAndLastName(String firstName, String lastName);

}
