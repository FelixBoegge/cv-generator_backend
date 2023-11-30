package com.fdmgroup.CVGenerator.controller;

import java.net.URI;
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
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.fdmgroup.CVGenerator.mapper.ExperienceMapper;
import com.fdmgroup.CVGenerator.model.Experience;
import com.fdmgroup.CVGenerator.service.ExperienceService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/v1/experience")
@CrossOrigin(origins="http://localhost:3000")
public class ExperienceController {

	private final ExperienceService experienceService;
	private final ExperienceMapper experienceMapper;
    
	
    public ExperienceController(ExperienceService experienceService, ExperienceMapper experienceMapper) {
		this.experienceService = experienceService;
		this.experienceMapper = experienceMapper;
	}

	@GetMapping
	public ResponseEntity<List<Experience>> getExperience() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(experienceService.getAllExperience());
	}

    @GetMapping("/{id}")
    public ResponseEntity<Experience> getExperienceById(@PathVariable int id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(experienceService.getExperienceById(id));
    }
    
    @GetMapping("findExperienceByCompanyName/{name}") //api/v1/experience/findExperienceByCompanyName/{name}
    private ResponseEntity<Experience> getExperienceCompanyName(@PathVariable String name) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(experienceService.findExperienceByCompanyName(name));
    }
    
    @PostMapping
    public ResponseEntity<Experience> addExperience(@Valid @RequestBody Experience experience) {
        Experience createdExperience = experienceService.addExperience(experience);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdExperience.getId())
                .toUri();
        return ResponseEntity
                .created(location)
                .body(createdExperience);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Experience> updateExperience(@Valid @RequestBody Experience experience, @PathVariable int id) {
        return ResponseEntity.ok(experienceService.updateExperienceById(experience, id));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExperience(@PathVariable int id) {
    	experienceService.deleteExperienceById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .build();
    }
	
}
