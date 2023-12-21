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

import com.fdmgroup.CVGenerator.model.StreamSpecifics;
import com.fdmgroup.CVGenerator.service.StreamSpecificsService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/v1/stream-specifics")
@CrossOrigin(origins="http://localhost:3000")
public class StreamSpecificsController {
	
	private final StreamSpecificsService streamSpecificsService;
	
    public StreamSpecificsController(StreamSpecificsService streamSpecificsService) {
        this.streamSpecificsService = streamSpecificsService;
    }

    @GetMapping
	public ResponseEntity<List<StreamSpecifics>> getStreamSpecifics() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(streamSpecificsService.getAllStreamSpecifics());
	}

//    @GetMapping("/{id}")
//    public ResponseEntity<StreamSpecifics> getStreamSpecificsById(@PathVariable int id) {
//        return ResponseEntity
//                .status(HttpStatus.OK)
//                .body(streamSpecificsService.getStreamSpecificsById(id));
//    }
    
    @GetMapping("/{stream}")
    public ResponseEntity<StreamSpecifics> getStreamSpecificsByStream(@PathVariable String stream) {
    	return ResponseEntity
    			.status(HttpStatus.OK)
    			.body(streamSpecificsService.getStreamSpecificByStream(stream));
    }
    
    @PostMapping
    public ResponseEntity<StreamSpecifics> addStreamSpecific(@Valid @RequestBody StreamSpecifics streamSpecific) {
        streamSpecificsService.addStreamSpecific(streamSpecific);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(streamSpecific.getId())
                .toUri();
        return ResponseEntity
                .created(location)
                .body(streamSpecific);
    }
    
    @PutMapping("/{stream}")
    public ResponseEntity<StreamSpecifics> updateStreamSpecific(@Valid @RequestBody StreamSpecifics streamSpecific, @PathVariable String stream) {
        return ResponseEntity.ok(streamSpecificsService.updateStreamSpecificByStream(streamSpecific, stream));
    }
    
    @DeleteMapping("/{stream}")
    public ResponseEntity<Void> deleteStreamSpecific(@PathVariable String stream) {
    	streamSpecificsService.deleteStreamSpecificByStream(stream);
        return ResponseEntity
                .status(HttpStatus.OK)
                .build();
    }
	
}
