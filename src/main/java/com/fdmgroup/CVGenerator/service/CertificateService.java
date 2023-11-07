package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.Certificate;
import com.fdmgroup.CVGenerator.repository.CertificateRepository;

@Service
public class CertificateService {
	
	private final CertificateRepository certificateRepo;
    public CertificateService(CertificateRepository certificateRepo) {
        super();
        this.certificateRepo = certificateRepo;
    }
    
    public List<Certificate> getAllCertificate() {
        return certificateRepo.findAll();
    }
	
    public Certificate getCertificateById(int id) {
        Optional<Certificate> certificateOptional = certificateRepo.findById(id);
        if (certificateOptional.isEmpty()) {
        	throw new ResourceNotFoundException("Certificate with id: " + id + " not found.");
        }
        return certificateOptional.get();
    }
    
    public Certificate addCertificate(Certificate certificate) {
        return certificateRepo.save(certificate);
    }
    
    public Certificate updateCertificateById (Certificate certificate, int id) {
        Optional<Certificate> certificateOptional = certificateRepo.findById(id);
        if (certificateOptional.isEmpty()) {
        	throw new ResourceNotFoundException("Certificate with id: " + id + " not found.");
        }
        certificate.setId(id);
        return certificateRepo.save(certificate);
    }
    
	public void deleteCertificateById(int id) {
		Optional<Certificate> certificateOptional = certificateRepo.findById(id);
		if (certificateOptional.isEmpty()) {
			throw new ResourceNotFoundException("Certificate with id: " + id + " not found.");
		}
		certificateRepo.deleteById(id);
	}
	
	public Certificate findCertificateByCertificateName (String certificateName) {
        Optional<Certificate> certificateOptional = certificateRepo.findCertificateByCertificateName(certificateName);
        if(certificateOptional.isEmpty()) {
        	throw new ResourceNotFoundException("Certificate not found with name: " + certificateName);
        }
        return certificateOptional.get();
    }
	
}
