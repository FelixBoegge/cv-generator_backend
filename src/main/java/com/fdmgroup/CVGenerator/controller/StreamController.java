package com.fdmgroup.CVGenerator.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdmgroup.CVGenerator.model.Location;
import com.fdmgroup.CVGenerator.model.Stream;
import com.fdmgroup.CVGenerator.service.LocationService;
import com.fdmgroup.CVGenerator.service.StreamService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value="/api/v1/stream")
@CrossOrigin(origins="http://localhost:3000")
@RequiredArgsConstructor
public class StreamController {

	private final StreamService streamService;
	
	@GetMapping
	public ResponseEntity<List<Stream>> getStreams() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(streamService.getAllStreams());
	}
	
	@PostMapping
	public ResponseEntity<Void> addStream(@Valid @RequestBody Stream stream){
		Stream addedStream = streamService.addStream(stream);
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.build();
	}
	
}
