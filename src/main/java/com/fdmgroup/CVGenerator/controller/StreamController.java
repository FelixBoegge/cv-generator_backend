package com.fdmgroup.CVGenerator.controller;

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

import com.fdmgroup.CVGenerator.model.Stream;
import com.fdmgroup.CVGenerator.service.StreamService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controller class for handling HTTP requests related to Stream entities.
 * Provides endpoints for retrieving and adding Streams.
 */
@RestController
@RequestMapping(value="/api/v1/stream")
@CrossOrigin(origins="http://localhost:3000")
@RequiredArgsConstructor
public class StreamController {

	private final StreamService streamService;
	
	/**
     * Retrieves a list of all Stream entities (names and dependent properties).
     *
     * @return A ResponseEntity containing a list of Stream entities with HTTP status OK.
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
     * @param stream The name of the stream.
     * @return A ResponseEntity containing the StreamSpecifics entity with HTTP status OK.
     */
    @GetMapping("/{streamName}")
    public ResponseEntity<Stream> getStreamByStreamName(@PathVariable String streamName) {
    	return ResponseEntity
    			.status(HttpStatus.OK)
    			.body(streamService.getByStreamName(streamName));
    }
	
    /**
     * Adds a new Stream entity.
     *
     * @param stream The Stream entity to add.
     * @return A ResponseEntity containing the added Stream entity with HTTP status Created.
     */
	@PostMapping
	public ResponseEntity<Void> addStream(@Valid @RequestBody Stream stream){
		streamService.addStream(stream);
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.build();
	}
	
	@PutMapping("/{streamName}")
	public ResponseEntity<Void> updateStreamByStreamName(@Valid @RequestBody Stream stream, @PathVariable String streamName ) {
		streamService.updateByStreamName(streamName, stream);
		return ResponseEntity
				.status(HttpStatus.OK)
				.build();
	}
	
	@DeleteMapping("/{streamName}")
	public ResponseEntity<Void> deleteStreamByStreamName(@PathVariable String streamName) {
		streamService.deleteByStreamName(streamName);
		return ResponseEntity
				.status(HttpStatus.OK)
				.build();
	}
	
}
