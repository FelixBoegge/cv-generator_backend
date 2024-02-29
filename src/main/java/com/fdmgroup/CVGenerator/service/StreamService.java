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

	private final StreamRepository streamRepository;

	public List<Stream> getAllStreams() {
		return streamRepository.findAll();
	}

	public Stream addStream(Stream stream) {
		return streamRepository.save(stream);
	}

	public Stream findByStream(String stream) {
		Optional<Stream> optStream = streamRepository.findByStream(stream);
		return optStream.orElseThrow(()->new ResourceNotFoundException("Stream '" + stream + "' not found"));
	}	
	
}
