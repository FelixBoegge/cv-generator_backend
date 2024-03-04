package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.StreamDependentProperties;
import com.fdmgroup.CVGenerator.repository.StreamDependentPropertiesRepository;

/**
 * Service class for managing operations related to StreamSpecifics entities.
 * Provides methods for retrieving, adding, updating, and deleting StreamSpecifics.
 * 
 * @deprecated use StreamService
 *
 */
@Service
public class StreamDependentPropertiesService {
	
	private final StreamDependentPropertiesRepository streamSpecificsRepo;
	
    public StreamDependentPropertiesService(StreamDependentPropertiesRepository streamSpecificsRepo) {
        this.streamSpecificsRepo = streamSpecificsRepo;
    }
    
    public List<StreamDependentProperties> getAllStreamSpecifics() {
        return streamSpecificsRepo.findAll();
    }   
    
    /**
     * Retrieves a StreamSpecifics entity by its ID.
     *
     * @param id The ID of the StreamSpecifics entity to retrieve.
     * @return The corresponding StreamSpecifics entity.
     * @throws ResourceNotFoundException if the entity is not found.
     */
    public StreamDependentProperties getStreamSpecificsById(int id) {
        Optional<StreamDependentProperties> streamSpecificsOptional = streamSpecificsRepo.findById(id);
        if (streamSpecificsOptional.isEmpty()) {
        	throw new ResourceNotFoundException("Stream Specific with id: " + id + " not found.");
        }
        return streamSpecificsOptional.get();
    }
    
    /**
     * Retrieves a StreamSpecifics entity by its stream name.
     *
     * @param stream The name of the stream.
     * @return The corresponding StreamSpecifics entity.
     * @throws ResourceNotFoundException if the entity is not found.
     */
    public StreamDependentProperties getStreamSpecificByStream(String stream) {
    	Optional<StreamDependentProperties> streamSpecificsOptional = streamSpecificsRepo.findByStream(stream);
    	if (streamSpecificsOptional.isEmpty()) {
    		throw new ResourceNotFoundException("Stream Specific with stream: " + stream + " not found.");
    	}
    	return streamSpecificsOptional.get();
    }
    
    /**
     * Adds a new StreamSpecifics entity.
     *
     * @param streamSpecific The StreamSpecifics entity to add.
     * @return The added StreamSpecifics entity.
     */
    public StreamDependentProperties addStreamSpecific(StreamDependentProperties streamSpecific) {
        return streamSpecificsRepo.save(streamSpecific);
    }
    
    /**
     * Updates a StreamSpecifics entity by its stream name.
     *
     * @param streamSpecific The updated StreamSpecifics entity.
     * @param stream         The name of the stream to update.
     * @return The updated StreamSpecifics entity.
     * @throws ResourceNotFoundException if the entity is not found.
     */
    public StreamDependentProperties updateStreamSpecificByStream (StreamDependentProperties streamSpecific, String stream) {
        Optional<StreamDependentProperties> streamSpecificsOptional = streamSpecificsRepo.findByStream(stream);
        if (streamSpecificsOptional.isEmpty()) {
        	throw new ResourceNotFoundException("Stream Specific with stream: " + stream + " not found.");
        }
        streamSpecific.setStream(stream);
        return streamSpecificsRepo.save(streamSpecific);
    }
    
    /**
     * Deletes a StreamSpecifics entity by its stream name.
     *
     * @param stream The name of the stream to delete.
     * @throws ResourceNotFoundException if the entity is not found.
     */
	public void deleteStreamSpecificByStream(String stream) {
		Optional<StreamDependentProperties> streamSpecificsOptional = streamSpecificsRepo.findByStream(stream);
		if (streamSpecificsOptional.isEmpty()) {
			throw new ResourceNotFoundException("Stream Specific with stream: " + stream + " not found.");
		}
		int id = streamSpecificsOptional.get().getId();
		streamSpecificsRepo.deleteById(id);
	}
	
}
