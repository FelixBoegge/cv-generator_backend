package com.fdmgroup.CVGenerator.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdmgroup.CVGenerator.model.Location; 
import com.fdmgroup.CVGenerator.model.LocationDependentProperties;
import com.fdmgroup.CVGenerator.service.LocationService;
import com.fdmgroup.CVGenerator.service.LocationDependentPropertiesService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controller class for handling HTTP requests related to LocationDependentProperties entities.
 * Provides endpoints for retrieving and adding LocationDependentProperties.
 */
@RestController
@RequestMapping(value = "/api/v1/min-max-number-input")
@CrossOrigin(origins="http://localhost:3000")
@RequiredArgsConstructor
public class LocationDependentPropertiesController {
	
	private final LocationDependentPropertiesService minMaxNumberInputService;
	private final LocationService locationService;
	
	// GET mapping to retrieve minimum and maximum number input settings
	@GetMapping
	public ResponseEntity<List<LocationDependentProperties>> getMinMaxNumberInput() {
		return ResponseEntity
				.status(HttpStatus.OK)// Respond with 200 OK status
				.body(minMaxNumberInputService.getAllMinMaxNumberInput());// Return MinMaxNumberInput retrieved from the service
	}
	
	@GetMapping("/{locationName}")
	public ResponseEntity<LocationDependentProperties> findMinMaxNumberInputByLocation(@PathVariable String locationName) {
		Location location = locationService.findByLocation(locationName);
		return ResponseEntity
				.status(HttpStatus.OK)// Respond with 200 OK status
				.body(minMaxNumberInputService.getMinMaxNumberInputByLocation(location));// Return MinMaxNumberInput retrieved from the service
	}
	
//	// PUT mapping to update minimum and maximum number input settings
//	@PutMapping("/{location}")
//	public ResponseEntity<Void> updateMinMaxNumberInput(
//			@Valid @RequestBody MinMaxNumberInput minMaxNumberInput,
//			@PathVariable String location) {
//		minMaxNumberInputService.updateMinMaxNumberInput(minMaxNumberInput);
//		return ResponseEntity
//				.status(HttpStatus.OK)
//				.build();
//	};
	
	
	@PostMapping
	public ResponseEntity<Void> addMinMaxNumberInput(@Valid @RequestBody LocationDependentProperties minMaxNumberInput) {
		minMaxNumberInputService.addMinMaxNumberInput(minMaxNumberInput);
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.build();
	};
	
}
