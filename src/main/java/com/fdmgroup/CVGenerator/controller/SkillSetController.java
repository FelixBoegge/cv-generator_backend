package com.fdmgroup.CVGenerator.controller;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.fdmgroup.CVGenerator.model.SkillSet;
import com.fdmgroup.CVGenerator.service.SkillSetService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/v1/skillsets")
@CrossOrigin(origins="http://localhost:3000")
public class SkillSetController {

	@Autowired private SkillSetService service;

	public SkillSetController(SkillSetService service) {
		this.service = service;
	}
	
	
	@GetMapping
	public ResponseEntity<List<SkillSet>> getSkillSets() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(service.getAllSkillSets());
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<SkillSet> getSkillSetById(@PathVariable int id) {
		SkillSet skillSet = service.getSkillSetById(id);
		if (skillSet != null) {
			return ResponseEntity
					.status(HttpStatus.OK)
					.body(skillSet);
		}
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.build();
	}
	
	
	@GetMapping("/skill-name/{skillName}")
	public ResponseEntity<SkillSet> getSkillSetByCategory(@PathVariable String skillName) {
		SkillSet skillSet = service.getSkillSetByName(skillName);
		if (skillSet != null) {
			return ResponseEntity
					.status(HttpStatus.OK)
					.body(skillSet);
		}
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.build();
	}
	
	
	@PostMapping
	public ResponseEntity<SkillSet> addSkillSet(@Valid @RequestBody SkillSet skillSet) {
		SkillSet addedSkillSet = service.addSkillSet(skillSet);
		if (addedSkillSet != null) {
			URI location = ServletUriComponentsBuilder
					.fromCurrentRequest()
					.path("/{id}")
					.buildAndExpand(addedSkillSet.getId())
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
	public ResponseEntity<SkillSet> updateSkillSet(@Valid @RequestBody SkillSet skillSet, @PathVariable int id) {
		SkillSet updatedSkillSet = service.updateSkillSet(skillSet, id);
		if (updatedSkillSet != null) {
			return ResponseEntity
					.ok(updatedSkillSet);
		}
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.build();
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteSkillSet(@PathVariable int id) {
		service.deleteSkillSetById(id);
		return ResponseEntity
				.status(HttpStatus.OK)
				.build();
	}
}
