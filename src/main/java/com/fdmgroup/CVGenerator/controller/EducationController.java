package com.fdmgroup.CVGenerator.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.fdmgroup.CVGenerator.model.Education;
import com.fdmgroup.CVGenerator.service.EducationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/v1/education")
@CrossOrigin(origins="http://localhost:3000")
public class EducationController {

	    private final EducationService educationService;
	    public EducationController(EducationService educationService) {
	        super();
	        this.educationService = educationService;
	    }
	
	    @GetMapping
		public ResponseEntity<List<Education>> getEducation() {
			return ResponseEntity
					.status(HttpStatus.OK)
					.body(educationService.getAllEducation());
		}
	
	    @GetMapping("/{id}")
	    public ResponseEntity<Education> getEducationById(@PathVariable int id) {
	        return ResponseEntity
	                .status(HttpStatus.OK)
	                .body(educationService.getEducationById(id));
	    }
	    
	    @GetMapping("findEducationByUniversityName/{name}") //api/v1/education/findEducationByUniversityName/{name}
	    private ResponseEntity<Education> getEducationUniversityName(@PathVariable String name) {
	        return ResponseEntity
	                .status(HttpStatus.OK)
	                .body(educationService.findEducationByUniversityName(name));
	    }
	    
	    @PostMapping
	    public ResponseEntity<Education> addEducation(@Valid @RequestBody Education education) {
	        educationService.addEducation(education);
	        URI location = ServletUriComponentsBuilder
	                .fromCurrentRequest()
	                .path("/{id}")
	                .buildAndExpand(education.getId())
	                .toUri();
	        return ResponseEntity
	                .created(location)
	                .body(education);
	    }
	    
	    @PutMapping("/{id}")
	    public ResponseEntity<Education> updateEducation(@Valid @RequestBody Education education, @PathVariable int id) {
	        return ResponseEntity.ok(educationService.updateEducationById(education, id));
	    }
	    
	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteEducation(@PathVariable int id) {
	        educationService.deleteEducationById(id);
	        return ResponseEntity
	                .status(HttpStatus.OK)
	                .build();
	    }
	    
}
