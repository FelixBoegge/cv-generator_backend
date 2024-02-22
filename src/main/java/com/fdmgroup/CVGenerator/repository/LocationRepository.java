package com.fdmgroup.CVGenerator.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.Location;

public interface LocationRepository extends JpaRepository<Location, Integer> {

}
