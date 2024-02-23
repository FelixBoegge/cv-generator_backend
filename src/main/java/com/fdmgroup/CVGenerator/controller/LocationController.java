package com.fdmgroup.CVGenerator.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdmgroup.CVGenerator.model.Location;
import com.fdmgroup.CVGenerator.service.LocationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value="/api/v1/location")
@CrossOrigin(origins="http://localhost:3000")
@RequiredArgsConstructor
public class LocationController {

	private final LocationService locationService;
	
	@GetMapping
	public ResponseEntity<List<Location>> getLocations() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(locationService.getAllLocations());
	}
	
	@PostMapping
	public ResponseEntity<Void> addLocation(@Valid @RequestBody Location location){
		Location addedLocation = locationService.addLocation(location);
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.build();
	}
	
}
