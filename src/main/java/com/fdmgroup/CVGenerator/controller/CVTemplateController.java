package com.fdmgroup.CVGenerator.controller;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fdmgroup.CVGenerator.DTO.CVTemplateDTOcreate;
import com.fdmgroup.CVGenerator.DTO.CVTemplateDTOget;
import com.fdmgroup.CVGenerator.mapper.CVTemplateMapper;
import com.fdmgroup.CVGenerator.model.CVTemplate;
import com.fdmgroup.CVGenerator.model.User;
import com.fdmgroup.CVGenerator.security.UserPrincipal;
import com.fdmgroup.CVGenerator.service.CVTemplateService;
import com.fdmgroup.CVGenerator.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * The CVTemplateController class handles HTTP requests related to CVTemplate
 * entities.
 * It provides endpoints for retrieving, adding, updating, and deleting
 * CVTemplate instances.
 * Additionally, it supports the generation of documents (Word and PDF) based on
 * CVTemplate data.
 * 
 * @RestController (Spring MVC controller.)
 *                 @RequestMapping("/api/v1/cv-template") Base URL mapping for
 *                 all endpoints in this controller.
 * @CrossOrigin(origins="http://localhost:3000") (Cross-Origin Resource Sharing
 *                                               (CORS).)
 * 
 * @param object of class CVTemplateService
 * @param obcect of class UserService
 * @param object of class CVTemplateMapper
 */
@RestController
@RequestMapping("/api/v1/cv-template")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class CVTemplateController {

	private final CVTemplateService cvTemplateService;
	private final UserService userService;
	private final CVTemplateMapper cvTemplateMapper;

	
	/**
	 * Retrieves a list of CVTemplateDTOget according to their related user.
	 * User is identified by the JWT which must be delivered in the header.
	 * 
	 * @param principal		The UserPrincipal which is associated with the JWT
	 * @return				A ResponseEntity of type List<CVTemplateDTOget> containing a list of all CVs which are associated to the user,
	 * 						found by the principal with HTTP status 200.
	 */
	@GetMapping("/your-cvs")
	public ResponseEntity<List<CVTemplateDTOget>> getCVTemplatesByToken(@AuthenticationPrincipal UserPrincipal principal) {
		List<CVTemplateDTOget> cvTemplatesDtoByUser = cvTemplateService.getCVTemplateByUser(principal.getUserEmail()).stream().map((cv) -> cvTemplateMapper.toDto(cv)).toList();
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(cvTemplatesDtoByUser);
	}
	

	/**
	 * 
	 * @param principal			The UserPrincipal which is associated with the JWT
	 * @param cvTemplateDTO 	Object of class CVTemplateDTOcreate to be added
	 * @return					A ResponseEntity of type Void with HTTP status 201.
	 */
	@PostMapping("/save")
	public ResponseEntity<Void> saveCVTemplate(
			@AuthenticationPrincipal UserPrincipal principal,
			@Valid @RequestBody CVTemplateDTOcreate cvTemplateDTO) {
		User user = userService.getUserByEmail(principal.getUserEmail());
		Optional<CVTemplate> optCvTemplate = cvTemplateService.getCVTemplateByLocationAndStream(cvTemplateDTO.getLocation(), cvTemplateDTO.getStream());
		if (!optCvTemplate.isEmpty()) {
			int idOfCvtemplateToUpdate = optCvTemplate.get().getId();
			cvTemplateService.deleteCVTemplate(idOfCvtemplateToUpdate);
		};
		cvTemplateService.addCVTemplate(cvTemplateMapper.toEntity(cvTemplateDTO, user));
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.build();
	}

	/**
	 * Provide a cvTemplateDTOcreate instance and returns its generated document based on
	 * the specified format.
	 *
	 * @param cvTemplateDTO The CVTemplateDTOcreate instance to generate a file from
	 * @param format     	The desired format for the generated document (default is
	 *                   	Word)
	 * @return 				ResponseEntity of type byte[] with the generated document content and HTTP status code 200,
	 * 						or HTTP status INTERNAL_SERVER_ERROR if an exception occurs during document generation.
	 */
	@PostMapping("/generate")
	public ResponseEntity<byte[]> generateCVTemplateFile(
			@Valid @RequestBody CVTemplateDTOcreate cvTemplateDTO,
			@AuthenticationPrincipal UserPrincipal principal,
			@RequestParam(name = "format", defaultValue = "Word") String format) {
		try {
			User user = userService.getUserByEmail(principal.getUserEmail());
			System.out.println(cvTemplateDTO.getExperiences());
			CVTemplate cvTemplateToGenerate = cvTemplateMapper.toEntity(cvTemplateDTO, user);
			byte[] documentContent = cvTemplateToGenerate.generateDocument(format);
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);

			return ResponseEntity.ok().headers(headers).body(documentContent);
		} catch (IOException | IllegalArgumentException e) {
			return ResponseEntity
					.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.build();
		}
	}
	
	
	// currently only for postman__________________________________________________________________
	
	/**
	 * Retrieves a list of all CVTemplateDToget instances.
	 *
	 * @return ResponseEntity of type list<CVTemplateDTOget> with the list of CVTemplateDTOget instances and HTTP status code 200.
	 */
	@GetMapping
	public ResponseEntity<List<CVTemplateDTOget>> getAllCVTemplates() {
		List<CVTemplateDTOget> cvTemplatesDtoGetAll = cvTemplateService.getAllCVTemplate().stream().map((cv) -> cvTemplateMapper.toDto(cv)).toList();

		return ResponseEntity
				.status(HttpStatus.OK)
				.body(cvTemplatesDtoGetAll);
	}

	/**
	 * Deletes a specific CVTemplate instance by ID.
	 *
	 * @param id	The ID of the CVTemplate to delete.
	 * @return		ResponseEntity with HTTP status OK.
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteCVTemplateById(@PathVariable int id) {
		cvTemplateService.deleteCVTemplate(id);
		return ResponseEntity
				.status(HttpStatus.OK)
				.build();
	}
	
}
