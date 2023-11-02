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

import com.fdmgroup.CVGenerator.model.FDMTraining;
import com.fdmgroup.CVGenerator.service.FDMTrainingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/v1/fdmtraining")
@CrossOrigin(origins="http://localhost:3000")
public class FDMTrainingController {
	
	private final FDMTrainingService fdmTrainingService;
	
    public FDMTrainingController(FDMTrainingService fdmTrainingService) {
        super();
        this.fdmTrainingService = fdmTrainingService;
    }

    @GetMapping
	public ResponseEntity<List<FDMTraining>> getFDMTraining() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(fdmTrainingService.getAllFDMTraining());
	}

    @GetMapping("/{id}")
    public ResponseEntity<FDMTraining> getFDMTrainingById(@PathVariable int id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(fdmTrainingService.getFDMTrainingById(id));
    }
    

    @PostMapping
    public ResponseEntity<FDMTraining> addFDMTraining(@Valid @RequestBody FDMTraining experience) {
        fdmTrainingService.addFDMTraining(experience);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(experience.getId())
                .toUri();
        return ResponseEntity
                .created(location)
                .body(experience);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<FDMTraining> updateFDMTraining(@Valid @RequestBody FDMTraining experience, @PathVariable int id) {
        return ResponseEntity.ok(fdmTrainingService.updateFDMTrainingById(experience, id));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFDMTraining(@PathVariable int id) {
    	fdmTrainingService.deleteFDMTrainingById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .build();
    }
	
}
