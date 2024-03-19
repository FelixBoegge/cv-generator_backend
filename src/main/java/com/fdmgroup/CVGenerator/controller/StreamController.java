package com.fdmgroup.CVGenerator.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdmgroup.CVGenerator.model.Stream;
import com.fdmgroup.CVGenerator.service.StreamService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controller class for handling HTTP requests related to Stream entities.
 * Provides endpoints for retrieving, adding and deleting Streams.
 * @param object of class StreamService.
 */
@RestController
@RequestMapping(value="/api/v1/stream")
@CrossOrigin(origins="http://localhost:3000")
@RequiredArgsConstructor
public class StreamController {

	private final StreamService streamService;
	
	
	/**
     * Retrieves a list of all Stream entities.
     * 
     * @return A ResponseEntity of type List<Stream> containing a list of Stream entities with HTTP status code 200.
     */
	@GetMapping
	public ResponseEntity<List<Stream>> getAllStreams() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(streamService.getAllStreams());
	}
	
	/**
     * Retrieves a Stream entity by its stream name.
     *
     * @param streamName	The name of the Stream.
     * @return				A ResponseEntity of type Stream containing the Stream entity with HTTP status 200.
     */
    @GetMapping("/{streamName}")
    public ResponseEntity<Stream> getStreamByStreamName(@PathVariable String streamName) {
    	return ResponseEntity
    			.status(HttpStatus.OK)
    			.body(streamService.getByStreamName(streamName));
    }
	

    // currently only for postman__________________________________________________________________
    
    /**
     * Adds a new Stream entity.
     *
     * @param stream	The Stream entity to add.
     * @return			A ResponseEntity of type Void and HTTP status code 201.
     */
	@PostMapping
	public ResponseEntity<Void> addStream(@Valid @RequestBody Stream stream){
		streamService.addStream(stream);
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.build();
	}
	
	/**
	 * Deletes a Stream entity by its stream name.
	 * 
	 * @param streamName	The name of the Stream.
	 * @return				A ResponseEntity of type Void and HTTP status code 200.
	 */
	@DeleteMapping("/{streamName}")
	public ResponseEntity<Void> deleteStreamByStreamName(@PathVariable String streamName) {
		streamService.deleteByStreamName(streamName);
		return ResponseEntity
				.status(HttpStatus.OK)
				.build();
	}
	
}
