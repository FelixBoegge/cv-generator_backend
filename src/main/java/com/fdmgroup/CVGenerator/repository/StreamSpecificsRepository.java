package com.fdmgroup.CVGenerator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.StreamSpecifics;

public interface StreamSpecificsRepository extends JpaRepository<StreamSpecifics, Integer> {

	Optional<StreamSpecifics> findByStream(String stream);

}
