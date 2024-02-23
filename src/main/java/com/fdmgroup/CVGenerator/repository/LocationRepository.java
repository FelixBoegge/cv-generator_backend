package com.fdmgroup.CVGenerator.repository;

import java.lang.StackWalker.Option;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.Location;

public interface LocationRepository extends JpaRepository<Location, Integer> {

	Optional<Location> findByLocation (String location);
}
