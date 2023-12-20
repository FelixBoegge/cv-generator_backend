package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.StreamSpecifics;
import com.fdmgroup.CVGenerator.repository.StreamSpecificsRepository;

@Service
public class StreamSpecificsService {
	
	private final StreamSpecificsRepository streamSpecificsRepo;
	
    public StreamSpecificsService(StreamSpecificsRepository streamSpecificsRepo) {
        this.streamSpecificsRepo = streamSpecificsRepo;
    }
    
    public List<StreamSpecifics> getAllStreamSpecifics() {
        return streamSpecificsRepo.findAll();
    }   
    
    public StreamSpecifics getStreamSpecificsById(int id) {
        Optional<StreamSpecifics> streamSpecificsOptional = streamSpecificsRepo.findById(id);
        if (streamSpecificsOptional.isEmpty()) {
        	throw new ResourceNotFoundException("Stream Specific with id: " + id + " not found.");
        }
        return streamSpecificsOptional.get();
    }
    
    public StreamSpecifics getStreamSpecificByStream(String stream) {
    	Optional<StreamSpecifics> streamSpecificsOptional = streamSpecificsRepo.findByStream(stream);
    	if (streamSpecificsOptional.isEmpty()) {
    		throw new ResourceNotFoundException("Stream Specific with stream: " + stream + " not found.");
    	}
    	return streamSpecificsOptional.get();
    }
    
    public StreamSpecifics addStreamSpecific(StreamSpecifics streamSpecific) {
        return streamSpecificsRepo.save(streamSpecific);
    }
    
    public StreamSpecifics updateStreamSpecificByStream (StreamSpecifics streamSpecific, String stream) {
        Optional<StreamSpecifics> streamSpecificsOptional = streamSpecificsRepo.findByStream(stream);
        if (streamSpecificsOptional.isEmpty()) {
        	throw new ResourceNotFoundException("Stream Specific with stream: " + stream + " not found.");
        }
        streamSpecific.setStream(stream);
        return streamSpecificsRepo.save(streamSpecific);
    }
    
	public void deleteStreamSpecificByStream(String stream) {
		Optional<StreamSpecifics> streamSpecificsOptional = streamSpecificsRepo.findByStream(stream);
		if (streamSpecificsOptional.isEmpty()) {
			throw new ResourceNotFoundException("Stream Specific with stream: " + stream + " not found.");
		}
		int id = streamSpecificsOptional.get().getId();
		streamSpecificsRepo.deleteById(id);
	}
	
}
