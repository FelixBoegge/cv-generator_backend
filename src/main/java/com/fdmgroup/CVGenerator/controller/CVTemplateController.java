package com.fdmgroup.CVGenerator.controller;

import java.io.IOException;
import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.fdmgroup.CVGenerator.mapper.CVTemplateMapper;
import com.fdmgroup.CVGenerator.model.CVTemplate;
import com.fdmgroup.CVGenerator.service.CVTemplateService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/cv-template")
@CrossOrigin(origins="http://localhost:3000")
public class CVTemplateController {
	
	@Autowired private CVTemplateService service;
	@Autowired private CVTemplateMapper cvTemplateMapper;
	

	public CVTemplateController(CVTemplateService service, CVTemplateMapper cvTemplateMapper) {
		super();
		this.service = service;
		this.cvTemplateMapper = cvTemplateMapper;
	}

	@GetMapping
	public ResponseEntity<List<CVTemplate>> getCVTemplates() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(service.getAllCVTemplate());
	}

	@GetMapping("/{id}")
	public ResponseEntity<CVTemplate> getCVTemplateById(@PathVariable int id) {
		CVTemplate CVTemplate = service.getCVTemplateById(id);
		if (CVTemplate != null) {
			return ResponseEntity
					.status(HttpStatus.OK)
					.body(CVTemplate);
		}
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.build();
	}

	@PostMapping
	public ResponseEntity<byte[]> addCVTemplate(
			@Valid @RequestBody CVTemplate cvTemplate,
			@RequestParam(name = "format", defaultValue = "Word") String format) {
		try {
			byte[] documentContent = cvTemplate.generateDocument(format);

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);

			service.addCVTemplate(cvTemplate);

			return ResponseEntity.ok().headers(headers).body(documentContent);
		} catch (IOException | IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<CVTemplate> updateCVTemplate(@Valid @RequestBody CVTemplate CVTemplate, @PathVariable int id) {
		CVTemplate updatedCVTemplate = service.updateCVTemplate(CVTemplate, id);
		if (updatedCVTemplate != null) {
			return ResponseEntity
					.ok(updatedCVTemplate);
		}
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.build();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteCVTemplate(@PathVariable int id) {
		service.deleteCVTemplate(id);
		return ResponseEntity
				.status(HttpStatus.OK)
				.build();
	}
	
	@GetMapping("/CreateFile/{id}")
	public ResponseEntity<CVTemplate> createWordFile(@PathVariable int id) throws IOException {
		CVTemplate CVTemplate = service.getCVTemplateById(id);
		if (CVTemplate != null) {
			
			CVTemplate.generateWord();
			
			return ResponseEntity
					.status(HttpStatus.OK)
					.body(CVTemplate);
		}
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.build();
	}
	
	@GetMapping("/CreatePDF/{id}")
	public ResponseEntity<CVTemplate> createPDFFile(@PathVariable int id) throws IOException {
		CVTemplate CVTemplate = service.getCVTemplateById(id);
		if (CVTemplate != null) {
			
			CVTemplate.generatePDF();
			
			return ResponseEntity
					.status(HttpStatus.OK)
					.body(CVTemplate);
		}
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.build();
	}

}
