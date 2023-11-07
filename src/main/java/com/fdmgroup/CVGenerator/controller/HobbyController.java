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

import com.fdmgroup.CVGenerator.model.Hobby;
import com.fdmgroup.CVGenerator.service.HobbyService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/v1/hobby")
@CrossOrigin(origins="http://localhost:3000")
public class HobbyController {

	private final HobbyService hobbyService;
    public HobbyController(HobbyService hobbyService) {
        super();
        this.hobbyService = hobbyService;
    }
    
    @GetMapping
	public ResponseEntity<List<Hobby>> getHobby() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(hobbyService.getAllHobby());
	}
    
    @GetMapping("/{id}")
    public ResponseEntity<Hobby> getHobbyById(@PathVariable int id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(hobbyService.getHobbyById(id));
    }
    
    @GetMapping("findHobbyByHobbyName/{hobbyName}") //api/v1/hobby/findCompetenceByCompetenceName/{hobbyName}
    private ResponseEntity<Hobby> getHobbyName(@PathVariable String hobbyName) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(hobbyService.findHobbyByHobbyName(hobbyName));
    }
    
    @PostMapping
    public ResponseEntity<Hobby> addHobby(@Valid @RequestBody Hobby hobby) {
    	hobbyService.addHobby(hobby);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(hobby.getId())
                .toUri();
        return ResponseEntity
                .created(location)
                .body(hobby);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Hobby> updateHobby(@Valid @RequestBody Hobby hobby, @PathVariable int id) {
        return ResponseEntity.ok(hobbyService.updateHobbyById(hobby, id));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHobby(@PathVariable int id) {
    	hobbyService.deleteHobbyById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .build();
    }
	
}
