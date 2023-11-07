package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.Language;
import com.fdmgroup.CVGenerator.repository.LanguageRepository;

@Service
public class LanguageService {

	private final LanguageRepository languageRepo;
    public LanguageService(LanguageRepository languageRepo) {
        super();
        this.languageRepo = languageRepo;
    }
    
    public List<Language> getAllLanguage() {
        return languageRepo.findAll();
    }   
    
    public Language getLanguageById(int id) {
        Optional<Language> languageOptional = languageRepo.findById(id);
        if (languageOptional.isEmpty()) {
        	throw new ResourceNotFoundException("Language with id: " + id + " not found.");
        }
        return languageOptional.get();
    }
    
    public Language addLanguage(Language language) {
        return languageRepo.save(language);
    }
    
    public Language updateLanguageById (Language language, int id) {
        Optional<Language> languageOptional = languageRepo.findById(id);
        if (languageOptional.isEmpty()) {
        	throw new ResourceNotFoundException("Language with id: " + id + " not found.");
        }
        language.setId(id);
        return languageRepo.save(language);

    }
    
	public void deleteLanguageById(int id) {
		Optional<Language> languageOptional = languageRepo.findById(id);
		if (languageOptional.isEmpty()) {
			throw new ResourceNotFoundException("Language with id: " + id + " not found.");
		}
		languageRepo.deleteById(id);
	}
	
	public Language findLanguageByLanguageType (String languageType) {
        Optional<Language> languageOptional = languageRepo.findLanguageByLanguageType(languageType);
        if(languageOptional.isEmpty()) {
        	throw new ResourceNotFoundException("Language not found with type: " + languageType);
        }
        return languageOptional.get();
    }
	
}
