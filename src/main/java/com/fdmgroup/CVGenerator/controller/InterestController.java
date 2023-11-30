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

import com.fdmgroup.CVGenerator.mapper.InterestMapper;
import com.fdmgroup.CVGenerator.model.Interest;
import com.fdmgroup.CVGenerator.service.InterestService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/v1/interest")
@CrossOrigin(origins="http://localhost:3000")
public class InterestController {
	
	private final InterestService interestService;
	private final InterestMapper interestMapper;
	
    
    public InterestController(InterestService interestService, InterestMapper interestMapper) {
		this.interestService = interestService;
		this.interestMapper = interestMapper;
	}

	@GetMapping
	public ResponseEntity<List<Interest>> getInterest() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(interestService.getAllInterest());
	}
    
    @GetMapping("/{id}")
    public ResponseEntity<Interest> getInterestById(@PathVariable int id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(interestService.getInterestById(id));
    }
    
    @GetMapping("findInterestByInterestName/{interestName}") //api/v1/interest/findInterestByInterestName/{interestName}
    private ResponseEntity<Interest> getInterestName(@PathVariable String interestName) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(interestService.findInterestByInterestName(interestName));
    }
    
    @PostMapping
    public ResponseEntity<Interest> addInterest(@Valid @RequestBody Interest interest) {
    	Interest createdInterest = interestService.addInterest(interest);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdInterest.getId())
                .toUri();
        return ResponseEntity
                .created(location)
                .body(createdInterest);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Interest> updateInterest(@Valid @RequestBody Interest interest, @PathVariable int id) {
        return ResponseEntity.ok(interestService.updateInterestById(interest, id));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInterest(@PathVariable int id) {
    	interestService.deleteInterestById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .build();
    }

}
