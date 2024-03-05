package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.Stream;
import com.fdmgroup.CVGenerator.repository.StreamRepository;

import lombok.RequiredArgsConstructor;

/**
 * Service class for managing operations related to Stream entities.
 * Provides methods for retrieving and adding Streams.
 */
@Service
@RequiredArgsConstructor
public class StreamService {

	private final StreamRepository streamRepo;

	
	// get all streams
	public List<Stream> getAllStreams() {
		return streamRepo.findAll();
	}
	
	// get by streamName
	public Stream getByStreamName(String streamName) {
		Optional<Stream> optStream = streamRepo.findByStreamName(streamName);
		return optStream.orElseThrow(()->new ResourceNotFoundException("Stream '" + streamName + "' not found"));
	}	

	// add new stream
	public void addStream(Stream stream) {
		streamRepo.save(stream);
	}
	
	// update by streamName
	public void updateByStreamName(String streamName, Stream newStream) {
		Optional<Stream> optStreamUpdate = streamRepo.findByStreamName(streamName);
		if (optStreamUpdate.isEmpty()) {
			throw new ResourceNotFoundException("Stream '" + streamName + "' not found");
		}
		newStream.setId(optStreamUpdate.get().getId());
		streamRepo.save(newStream);
	}
	
	// delete by streamName
	public void deleteByStreamName(String streamName) {
		Optional<Stream> optStreamDelete = streamRepo.findByStreamName(streamName);
		if (optStreamDelete.isEmpty()) {
			throw new ResourceNotFoundException("Stream '" + streamName + "' not found");
		}
		streamRepo.deleteByStreamName(streamName);
	}

}
