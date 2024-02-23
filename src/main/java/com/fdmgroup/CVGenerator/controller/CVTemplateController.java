package com.fdmgroup.CVGenerator.controller;

import java.io.IOException;
import java.util.List;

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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fdmgroup.CVGenerator.DTO.CVTemplateDTONew;
import com.fdmgroup.CVGenerator.DTO.CVTemplateDTOcreate;
import com.fdmgroup.CVGenerator.mapper.CVTemplateMapper;
import com.fdmgroup.CVGenerator.model.CVTemplate;
import com.fdmgroup.CVGenerator.model.Location;
import com.fdmgroup.CVGenerator.model.Stream;
import com.fdmgroup.CVGenerator.repository.LocationRepository;
import com.fdmgroup.CVGenerator.model.User;
import com.fdmgroup.CVGenerator.security.UserPrincipal;
import com.fdmgroup.CVGenerator.service.CVTemplateService;
import com.fdmgroup.CVGenerator.service.LocationService;
import com.fdmgroup.CVGenerator.service.StreamService;
import com.fdmgroup.CVGenerator.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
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
 */
@RestController
@RequestMapping("/api/v1/cv-template")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class CVTemplateController {

	private final CVTemplateService cvTemplateService;
	private final UserService userService;
	private final CVTemplateMapper cvTemplateMapper;
	@Autowired
	private CVTemplateService cvTemplateService;
	@Autowired
	private CVTemplateMapper cvTemplateMapper;

	@Autowired
	private LocationService locationService;
	@Autowired
	private StreamService streamService;

	/**
	 * Constructs a new CVTemplateController with the specified cvTemplateServices
	 * and mapper.
	 *
	 * @param cvTemplateService The CVTemplateService for handling business logic.
	 * @param cvTemplateMapper  The CVTemplateMapper for converting DTOs to
	 *                          entities.
	 */
	public CVTemplateController(CVTemplateService cvTemplateService, CVTemplateMapper cvTemplateMapper) {
		super();
		this.cvTemplateService = cvTemplateService;
		this.cvTemplateMapper = cvTemplateMapper;
	}

	/**
	 * Retrieves a list of all CVTemplate instances.
	 *
	 * @return ResponseEntity with the list of CVTemplate instances and HTTP status
	 *         OK.
	 */
	@GetMapping
	public ResponseEntity<List<CVTemplate>> getCVTemplates() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(cvTemplateService.getAllCVTemplate());
	}

	/**
	 * Retrieves a specific CVTemplate instance by ID.
	 *
	 * @param id The ID of the CVTemplate to retrieve.
	 * @return ResponseEntity with the retrieved CVTemplate instance and HTTP status
	 *         OK,
	 *         or HTTP status NOT_FOUND if the CVTemplate is not found.
	 */
	@GetMapping("/{id}")
	public ResponseEntity<CVTemplate> getCVTemplateById(@PathVariable int id) {
		CVTemplate CVTemplate = cvTemplateService.getCVTemplateById(id);
		if (CVTemplate != null) {
			return ResponseEntity
					.status(HttpStatus.OK)
					.body(CVTemplate);
		}
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.build();
	}

	@GetMapping("/your-cvs")
	public ResponseEntity<List<CVTemplate>> getCVTemplateByUser(HttpServletRequest request) {
		Principal principal = request.getUserPrincipal();
		List<CVTemplate> cvTemplatesByUser = cvTemplateService.getCVTemplateByUser(principal.getName());
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(cvTemplatesByUser);
	}

	/**
	 * Adds a new CVTemplate instance and returns its generated document based on
	 * the specified format.
	 *
	 * @param cvTemplate The CVTemplate instance to add.
	 * @param format     The desired format for the generated document (default is
	 *                   Word).
	 * @return ResponseEntity with the generated document content and HTTP status
	 *         OK,
	 *         or HTTP status INTERNAL_SERVER_ERROR if an exception occurs during
	 *         document generation.
	 */
	@PostMapping("/generate")
	public ResponseEntity<byte[]> generateCVTemplateFile(
			@Valid @RequestBody CVTemplateDTOcreate cvTemplateDTO,
			@AuthenticationPrincipal UserPrincipal principal,
			@RequestParam(name = "format", defaultValue = "Word") String format) {
		try {
			User user = userService.getUserByEmail(principal.getUserEmail());
			CVTemplate cvTemplateToGenerate = cvTemplateMapper.toEntity(cvTemplateDTO, user);
			byte[] documentContent = cvTemplateToGenerate.generateDocument(format);
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);

			cvTemplateService.addCVTemplate(cvTemplate);

			return ResponseEntity.ok().headers(headers).body(documentContent);
		} catch (IOException | IllegalArgumentException e) {
			return ResponseEntity
					.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.build();
		}
	}

	/**
	 * Updates an existing CVTemplate instance by ID.
	 *
	 * @param CVTemplate The updated CVTemplate instance.
	 * @param id         The ID of the CVTemplate to update.
	 * @return ResponseEntity with the updated CVTemplate instance and HTTP status
	 *         OK,
	 *         or HTTP status NOT_FOUND if the CVTemplate is not found.
	 */
	@PutMapping("/{id}")
	public ResponseEntity<CVTemplate> updateCVTemplate(@Valid @RequestBody CVTemplate CVTemplate,
			@PathVariable int id) {
		CVTemplate updatedCVTemplate = cvTemplateService.updateCVTemplate(CVTemplate, id);
		if (updatedCVTemplate != null) {
			return ResponseEntity
					.status(HttpStatus.UNAUTHORIZED)
					.build();
		}
		cvTemplateService.updateCVTemplate(newCVTemplate, id);
		return ResponseEntity
				.status(HttpStatus.OK)
				.build();
	}

	/**
	 * Deletes a specific CVTemplate instance by ID.
	 *
	 * @param id The ID of the CVTemplate to delete.
	 * @return ResponseEntity with HTTP status OK.
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteCVTemplate(
			@PathVariable int id,
			@AuthenticationPrincipal UserPrincipal principal) {
		CVTemplate cvTemplateToDelete = cvTemplateService.getCVTemplateById(id);
		User user = userService.getUserByEmail(principal.getUserEmail());
		if (cvTemplateToDelete.getUser() != user) {
			return ResponseEntity
					.status(HttpStatus.UNAUTHORIZED)
					.build();
		}
		cvTemplateService.deleteCVTemplate(id);
		return ResponseEntity
				.status(HttpStatus.OK)
				.build();
	}

	/**
	 * Generates a Word document for a specific CVTemplate instance by ID.
	 *
	 * @param id The ID of the CVTemplate to generate the Word document for.
	 * @return ResponseEntity with the generated Word document and HTTP status OK,
	 *         or HTTP status NOT_FOUND if the CVTemplate is not found.
	 * @throws IOException if an I/O exception occurs during document generation.
	 */
	@GetMapping("/CreateFile/{id}")
	public ResponseEntity<CVTemplate> createWordFile(@PathVariable int id) throws IOException {
		CVTemplate CVTemplate = cvTemplateService.getCVTemplateById(id);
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

	/**
	 * Generates a PDF document for a specific CVTemplate instance by ID.
	 *
	 * @param id The ID of the CVTemplate to generate the PDF document for.
	 * @return ResponseEntity with the generated PDF document and HTTP status OK,
	 *         or HTTP status NOT_FOUND if the CVTemplate is not found.
	 * @throws IOException if an I/O exception occurs during document generation.
	 */
	@GetMapping("/CreatePDF/{id}")
	public ResponseEntity<CVTemplate> createPDFFile(@PathVariable int id) throws IOException {
		CVTemplate CVTemplate = cvTemplateService.getCVTemplateById(id);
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
