package com.fdmgroup.CVGenerator.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.Location;
import com.fdmgroup.CVGenerator.model.LocationDependentProperties;

public interface LocationDependentPropertiesRepository extends JpaRepository<LocationDependentProperties, Integer> {

	LocationDependentProperties findByLocation(Location location);

}
