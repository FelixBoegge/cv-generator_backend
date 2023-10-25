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

import com.fdmgroup.CVGenerator.model.BusinessCV;
import com.fdmgroup.CVGenerator.service.BusinessCVService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/business-cv")
public class BusinessCVController {

	@Autowired
	private BusinessCVService service;

	public BusinessCVController(BusinessCVService service) {
		this.service = service;
	}

	@GetMapping
	public ResponseEntity<List<BusinessCV>> getBusinessCVs() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(service.getAllBusinessCV());
	}

	@GetMapping("/{id}")
	public ResponseEntity<BusinessCV> getBusinessCVById(@PathVariable int id) {
		BusinessCV businessCv = service.getBusinessCVById(id);
		if (businessCv != null) {
			return ResponseEntity
					.status(HttpStatus.OK)
					.body(businessCv);
		}
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.build();
	}

	@PostMapping
	public ResponseEntity<BusinessCV> addBusinessCV(@Valid @RequestBody BusinessCV businessCv) {
		BusinessCV addedBusinessCv = service.addBusinessCV(businessCv);
		if (addedBusinessCv != null) {
			URI location = ServletUriComponentsBuilder
					.fromCurrentRequest()
					.path("/{id}")
					.buildAndExpand(addedBusinessCv.getId())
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
	public ResponseEntity<BusinessCV> updateBusinessCV(@Valid @RequestBody BusinessCV businessCv, @PathVariable int id) {
		BusinessCV updatedBusinessCv = service.updateBusinessCV(businessCv, id);
		if (updatedBusinessCv != null) {
			return ResponseEntity
					.ok(updatedBusinessCv);
		}
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.build();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteBusinessCV(@PathVariable int id) {
		service.deleteBusinessCV(id);
		return ResponseEntity
				.status(HttpStatus.OK)
				.build();
	}

}
