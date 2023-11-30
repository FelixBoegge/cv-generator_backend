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

import com.fdmgroup.CVGenerator.mapper.LanguageMapper;
import com.fdmgroup.CVGenerator.model.Language;
import com.fdmgroup.CVGenerator.service.LanguageService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/v1/language")
@CrossOrigin(origins="http://localhost:3000")
public class LanguageController {

	private final LanguageService languageService;
	private final LanguageMapper languageMapper;
	
    
    public LanguageController(LanguageService languageService, LanguageMapper languageMapper) {
		this.languageService = languageService;
		this.languageMapper = languageMapper;
	}

	@GetMapping
	public ResponseEntity<List<Language>> getLanguage() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(languageService.getAllLanguage());
	}

    @GetMapping("/{id}")
    public ResponseEntity<Language> getLanguageById(@PathVariable int id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(languageService.getLanguageById(id));
    }
    
    @GetMapping("findLanguageByLanguageType/{languageType}") //api/v1/language/findLanguageByLanguageType/{languageType}
    private ResponseEntity<Language> getLanguageType(@PathVariable String languageType) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(languageService.findLanguageByLanguageType(languageType));
    }
    
    @PostMapping
    public ResponseEntity<Language> addLanguage(@Valid @RequestBody Language language) {
    	Language createdLanguage = languageService.addLanguage(language);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdLanguage.getId())
                .toUri();
        return ResponseEntity
                .created(location)
                .body(createdLanguage);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Language> updateLanguage(@Valid @RequestBody Language language, @PathVariable int id) {
        return ResponseEntity.ok(languageService.updateLanguageById(language, id));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLanguage(@PathVariable int id) {
    	languageService.deleteLanguageById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .build();
    }
	
}
