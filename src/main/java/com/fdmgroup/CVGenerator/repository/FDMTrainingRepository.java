package com.fdmgroup.CVGenerator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.FDMTraining;

public interface FDMTrainingRepository extends JpaRepository<FDMTraining, Integer> {

	Optional<FDMTraining> findByName(String name);

}
