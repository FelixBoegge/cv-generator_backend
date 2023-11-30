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

import com.fdmgroup.CVGenerator.mapper.CertificateMapper;
import com.fdmgroup.CVGenerator.model.Certificate;
import com.fdmgroup.CVGenerator.service.CertificateService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/v1/certificate")
@CrossOrigin(origins="http://localhost:3000")
public class CertificateController {

	private final CertificateService certificateService;
	private final CertificateMapper certificateMapper;
	
    
    public CertificateController(CertificateService certificateService, CertificateMapper certificateMapper) {
		this.certificateService = certificateService;
		this.certificateMapper = certificateMapper;
	}

	@GetMapping
	public ResponseEntity<List<Certificate>> getCertificate() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(certificateService.getAllCertificate());
	}
    
    @GetMapping("/{id}")
    public ResponseEntity<Certificate> getCertificateById(@PathVariable int id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(certificateService.getCertificateById(id));
    }
    
    @GetMapping("findCertificateByCertificateName/{certificateName}") //api/v1/certificate/findCertificateByCertificateName/{certificateName}
    private ResponseEntity<Certificate> getCertificateName(@PathVariable String certificateName) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(certificateService.findCertificateByCertificateName(certificateName));
    }
    
    @PostMapping
    public ResponseEntity<Certificate> addCertificate(@Valid @RequestBody Certificate certificate) {
    	Certificate creadedCertificate = certificateService.addCertificate(certificate);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(creadedCertificate.getId())
                .toUri();
        return ResponseEntity
                .created(location)
                .body(creadedCertificate);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Certificate> updateCertificate(@Valid @RequestBody Certificate certificate, @PathVariable int id) {
        return ResponseEntity.ok(certificateService.updateCertificateById(certificate, id));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCertificate(@PathVariable int id) {
    	certificateService.deleteCertificateById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .build();
    }
    
}
