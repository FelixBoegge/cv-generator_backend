package com.fdmgroup.CVGenerator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.StreamDependentProperties;

/**
 * @deprecated use StreamRepository
 */
public interface StreamDependentPropertiesRepository extends JpaRepository<StreamDependentProperties, Integer> {

	Optional<StreamDependentProperties> findByStream(String stream);

}
