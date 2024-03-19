package com.fdmgroup.CVGenerator.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdmgroup.CVGenerator.model.Location;
import com.fdmgroup.CVGenerator.service.LocationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controller class for handling HTTP requests related to Location entities.
 * Provides endpoints for retrieving, adding and deleting Locations.
 * @param object of class LocationService.
 */
@RestController
@RequestMapping(value="/api/v1/location")
@CrossOrigin(origins="http://localhost:3000")
@RequiredArgsConstructor
public class LocationController {

	private final LocationService locationService;
	
	
	/**
     * Retrieves a list of all Location entities.
     *
     * @return A ResponseEntity of type List<Location> containing a list of Location entities with HTTP status code 200.
     */
	@GetMapping
	public ResponseEntity<List<Location>> getAllLocations() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(locationService.getAllLocations());
	}
	
	/**
	 * Retrieves a Location entity by its location name.
     *
     * @param locationName	The name of the location.
     * @return 				A ResponseEntity of type Location containing the Location entity with HTTP status 200.
	 */
	@GetMapping("/{locationName}")
	public ResponseEntity<Location> getLocationByLocationName(@PathVariable String locationName) {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(locationService.getByLocationName(locationName));
	}
	
	
	// currently only for postman__________________________________________________________________
	
	/**
     * Adds a new Location entity.
     *
     * @param location		The Location entity to add.
     * @return 				A ResponseEntity of type Void and HTTP status code 201.
     */
	@PostMapping
	public ResponseEntity<Void> addLocation(@Valid @RequestBody Location location){
		locationService.addLocation(location);
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.build();
	}
	
	/**
	 * Deletes a Location entity by its location name.
	 * 
	 * @param locationName	The name of the Location.
	 * @return 				A ResponseEntity of type Void and HTTP status code 200.
	 */
	@DeleteMapping("/{locationName}")
	public ResponseEntity<Void> deleteLocationByLocationName(@PathVariable String locationName) {
		locationService.deleteByLocationName(locationName);
		return ResponseEntity
				.status(HttpStatus.OK)
				.build();
	}
	
}
