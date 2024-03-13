package com.fdmgroup.CVGenerator.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdmgroup.CVGenerator.model.Location;
import com.fdmgroup.CVGenerator.service.LocationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controller class for handling HTTP requests related to Location entities.
 * Provides endpoints for retrieving and adding Location.
 */
@RestController
@RequestMapping(value="/api/v1/location")
@CrossOrigin(origins="http://localhost:3000")
@RequiredArgsConstructor
public class LocationController {

	private final LocationService locationService;
	
	/**
     * Retrieves a list of all Location entities (names and dependent properties).
     *
     * @return A ResponseEntity containing a list of Location entities with HTTP status OK.
     */
	@GetMapping
	public ResponseEntity<List<Location>> getAllLocations() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(locationService.getAllLocations());
	}
	
	
	@GetMapping("/{locationName}")
	public ResponseEntity<Location> getLocationByLocationName(@PathVariable String locationName) {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(locationService.getByLocationName(locationName));
	}
	
	/**
     * Adds a new Location entity.
     *
     * @param location The Location entity to add.
     * @return A ResponseEntity containing HTTP status Created.
     */
	@PostMapping
	public ResponseEntity<Void> addLocation(@Valid @RequestBody Location location){
		locationService.addLocation(location);
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.build();
	}
	
	@PutMapping("/{locationName}")
	public ResponseEntity<Void> updateLocationByLocationName(@Valid @RequestBody Location location, @PathVariable String locationName ) {
		locationService.updateByLocationName(locationName, location);
		return ResponseEntity
				.status(HttpStatus.OK)
				.build();
	}
	
	@DeleteMapping("/{locationName}")
	public ResponseEntity<Void> deleteLocationByLocationName(@PathVariable String locationName) {
		locationService.deleteByLocationName(locationName);
		return ResponseEntity
				.status(HttpStatus.OK)
				.build();
	}
	
	
}
