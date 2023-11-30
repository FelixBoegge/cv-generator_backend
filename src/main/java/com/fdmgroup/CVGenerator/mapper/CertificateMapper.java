package com.fdmgroup.CVGenerator.mapper;

import org.springframework.stereotype.Component;

import com.fdmgroup.CVGenerator.DTO.CertificateDTOcreate;
import com.fdmgroup.CVGenerator.model.Certificate;

@Component
public class CertificateMapper {
	
	public CertificateMapper() {}
	
	
	public Certificate toEntity(CertificateDTOcreate dto) {
		
		Certificate newCertificate = new Certificate();
		
		newCertificate.setCertificateName(dto.getCertificateName());
		newCertificate.setCvTemplate(dto.getCvTemplate());
		
		return newCertificate;
	}
	
}
