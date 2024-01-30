package com.fdmgroup.CVGenerator.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdmgroup.CVGenerator.model.MinMaxNumberInput;
import com.fdmgroup.CVGenerator.service.MinMaxNumberInputService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/v1/min-max-number-input")
@CrossOrigin(origins="http://localhost:3000")
public class MinMaxNumberInputController {
	
	private final MinMaxNumberInputService service;

	// Constructor injection of MinMaxNumberInputService
	public MinMaxNumberInputController(MinMaxNumberInputService service) {
		this.service = service;
	}
	
	// GET mapping to retrieve minimum and maximum number input settings
	@GetMapping
	public ResponseEntity<MinMaxNumberInput> getMinMaxNumberInput() {
		return ResponseEntity
				.status(HttpStatus.OK)// Respond with 200 OK status
				.body(service.getMinMaxNumberInput());// Return MinMaxNumberInput retrieved from the service
	}
	
	// PUT mapping to update minimum and maximum number input settings
	@PutMapping
	public ResponseEntity<MinMaxNumberInput> updateMinMaxNumberInput(@Valid @RequestBody MinMaxNumberInput minMaxNumberInput) {
		return ResponseEntity.ok(service.updateMinMaxNumberInput(minMaxNumberInput));
	}
	
	
}
