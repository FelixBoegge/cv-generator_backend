package com.fdmgroup.CVGenerator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.Certificate;

public interface CertificateRepository extends JpaRepository<Certificate, Integer>{

	Optional<Certificate> findCertificateByCertificateName (String certificateName);
	
}
