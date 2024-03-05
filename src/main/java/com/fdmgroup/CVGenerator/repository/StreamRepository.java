package com.fdmgroup.CVGenerator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.Stream;


public interface StreamRepository extends JpaRepository<Stream, Integer>{
	
	Optional<Stream> findByStreamName(String streamName);
	
	void deleteByStreamName(String streamName);
	
}
