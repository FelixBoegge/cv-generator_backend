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

import com.fdmgroup.CVGenerator.mapper.CompetenceMapper;
import com.fdmgroup.CVGenerator.model.Competence;
import com.fdmgroup.CVGenerator.service.CompetenceService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/v1/competence")
@CrossOrigin(origins="http://localhost:3000")
public class CompetenceController {

	private final CompetenceService competenceService;
	private final CompetenceMapper competenceMapper;
	
	
    public CompetenceController(CompetenceService competenceService, CompetenceMapper competenceMapper) {
		this.competenceService = competenceService;
		this.competenceMapper = competenceMapper;
	}

	@GetMapping
	public ResponseEntity<List<Competence>> getCompetence() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(competenceService.getAllCompetence());
	}

    @GetMapping("/{id}")
    public ResponseEntity<Competence> getCompetenceById(@PathVariable int id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(competenceService.getCompetenceById(id));
    }
  
    @GetMapping("findCompetenceByCompetenceName/{competenceName}") //api/v1/competence/findCompetenceByCompetenceName/{competenceName}
    private ResponseEntity<Competence> getCompetenceName(@PathVariable String competenceName) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(competenceService.findCompetenceByCompetenceName(competenceName));
    }
    
    @PostMapping
    public ResponseEntity<Competence> addCompetence(@Valid @RequestBody Competence competence) {
    	Competence createdCompetence = competenceService.addCompetence(competence);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdCompetence.getId())
                .toUri();
        return ResponseEntity
                .created(location)
                .body(createdCompetence);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Competence> updateCompetence(@Valid @RequestBody Competence competence, @PathVariable int id) {
        return ResponseEntity.ok(competenceService.updateCompetenceById(competence, id));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompetence(@PathVariable int id) {
    	competenceService.deleteCompetenceById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .build();
    }
	
	
}
