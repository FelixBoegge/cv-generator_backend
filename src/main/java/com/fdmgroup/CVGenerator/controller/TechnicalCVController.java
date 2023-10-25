package com.fdmgroup.CVGenerator.controller;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.fdmgroup.CVGenerator.model.TechnicalCV;
import com.fdmgroup.CVGenerator.service.TechnicalCVService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/technical-cv")
public class TechnicalCVController {
	
	@Autowired
	private TechnicalCVService service;

	public TechnicalCVController(TechnicalCVService service) {
		this.service = service;
	}

	@GetMapping
	public ResponseEntity<List<TechnicalCV>> getTechnicalCVs() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(service.getAllTechnicalCV());
	}

	@GetMapping("/{id}")
	public ResponseEntity<TechnicalCV> getTechnicalCVById(@PathVariable int id) {
		TechnicalCV technicalCv = service.getTechnicalCVById(id);
		if (technicalCv != null) {
			return ResponseEntity
					.status(HttpStatus.OK)
					.body(technicalCv);
		}
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.build();
	}

	@PostMapping
	public ResponseEntity<TechnicalCV> addTechnicalCV(@Valid @RequestBody TechnicalCV technicalCv) {
		TechnicalCV addedTechnicalCv = service.addTechnicalCV(technicalCv);
		if (addedTechnicalCv != null) {
			URI location = ServletUriComponentsBuilder
					.fromCurrentRequest()
					.path("/{id}")
					.buildAndExpand(addedTechnicalCv.getId())
					.toUri();
			return ResponseEntity
					.created(location)
					.build();
		}
		return ResponseEntity
				.status(HttpStatus.CONFLICT)
				.build();
	}

	@PutMapping("/{id}")
	public ResponseEntity<TechnicalCV> updateTechnicalCV(@Valid @RequestBody TechnicalCV technicalCv, @PathVariable int id) {
		TechnicalCV updatedTechnicalCv = service.updateTechnicalCV(technicalCv, id);
		if (updatedTechnicalCv != null) {
			return ResponseEntity
					.ok(updatedTechnicalCv);
		}
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.build();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteTechnicalCV(@PathVariable int id) {
		service.deleteTechnicalCV(id);
		return ResponseEntity
				.status(HttpStatus.OK)
				.build();
	}

}
