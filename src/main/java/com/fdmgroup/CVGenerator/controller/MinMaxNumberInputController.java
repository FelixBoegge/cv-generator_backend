package com.fdmgroup.CVGenerator.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdmgroup.CVGenerator.model.MinMaxNumberInput;
import com.fdmgroup.CVGenerator.service.MinMaxNumberInputService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value = "/api/v1/min-max-number-input")
@CrossOrigin(origins="http://localhost:3000")
@RequiredArgsConstructor
public class MinMaxNumberInputController {
	
	private final MinMaxNumberInputService minMaxNumberInputService;
	
	// temp
	// GET mapping to retrieve minimum and maximum number input settings
	@GetMapping
	public ResponseEntity<MinMaxNumberInput> getMinMaxNumberInput() {
		return ResponseEntity
				.status(HttpStatus.OK)// Respond with 200 OK status
				.body(minMaxNumberInputService.get1MinMaxNumberInput());// Return MinMaxNumberInput retrieved from the service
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
	public ResponseEntity<Void> addMinMaxNumberInput(@Valid @RequestBody MinMaxNumberInput minMaxNumberInput) {
		minMaxNumberInputService.addMinMaxNumberInput(minMaxNumberInput);
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.build();
	};
	
}
