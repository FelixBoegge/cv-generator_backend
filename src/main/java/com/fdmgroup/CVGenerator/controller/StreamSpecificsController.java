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

import com.fdmgroup.CVGenerator.model.StreamDependentProperties;
import com.fdmgroup.CVGenerator.service.StreamDependentPropertiesService;

import jakarta.validation.Valid;

/**
 * @deprecated use StreamController
 * 
 * Controller class for handling HTTP requests related to StreamSpecifics entities.
 * Provides endpoints for retrieving, adding, updating, and deleting StreamSpecifics.
 *
 */
@RestController
@RequestMapping(value = "/api/v1/stream-specifics")
@CrossOrigin(origins="http://localhost:3000")
public class StreamSpecificsController {
	
	private final StreamDependentPropertiesService streamSpecificsService;
	
    public StreamSpecificsController(StreamDependentPropertiesService streamSpecificsService) {
        this.streamSpecificsService = streamSpecificsService;
    }
    
    /**
     * Retrieves a list of all StreamSpecifics entities.
     *
     * @return A ResponseEntity containing a list of StreamSpecifics entities with HTTP status OK.
     */
    @GetMapping
	public ResponseEntity<List<StreamDependentProperties>> getStreamSpecifics() {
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
    
    /**
     * Retrieves a StreamSpecifics entity by its stream name.
     *
     * @param stream The name of the stream.
     * @return A ResponseEntity containing the StreamSpecifics entity with HTTP status OK.
     */
    @GetMapping("/{stream}")
    public ResponseEntity<StreamDependentProperties> getStreamSpecificsByStream(@PathVariable String stream) {
    	return ResponseEntity
    			.status(HttpStatus.OK)
    			.body(streamSpecificsService.getStreamSpecificByStream(stream));
    }
    
    /**
     * Adds a new StreamSpecifics entity.
     *
     * @param streamSpecific The StreamSpecifics entity to add.
     * @return A ResponseEntity containing the added StreamSpecifics entity with HTTP status Created.
     */
    @PostMapping
    public ResponseEntity<StreamDependentProperties> addStreamSpecific(@Valid @RequestBody StreamDependentProperties streamSpecific) {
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
    
    /**
     * Updates a StreamSpecifics entity by its stream name.
     *
     * @param streamSpecific The updated StreamSpecifics entity.
     * @param stream         The name of the stream to update.
     * @return A ResponseEntity containing the updated StreamSpecifics entity with HTTP status OK.
     */
    @PutMapping("/{stream}")
    public ResponseEntity<StreamDependentProperties> updateStreamSpecific(@Valid @RequestBody StreamDependentProperties streamSpecific, @PathVariable String stream) {
        return ResponseEntity.ok(streamSpecificsService.updateStreamSpecificByStream(streamSpecific, stream));
    }
    
    /**
     * Deletes a StreamSpecifics entity by its stream name.
     *
     * @param stream The name of the stream to delete.
     * @return An empty ResponseEntity with HTTP status OK.
     */
    @DeleteMapping("/{stream}")
    public ResponseEntity<Void> deleteStreamSpecific(@PathVariable String stream) {
    	streamSpecificsService.deleteStreamSpecificByStream(stream);
        return ResponseEntity
                .status(HttpStatus.OK)
                .build();
    }
	
}
