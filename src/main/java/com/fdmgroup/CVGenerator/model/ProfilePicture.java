package com.fdmgroup.CVGenerator.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import java.util.Base64;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "profile_pictures")
public class ProfilePicture {
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "picture_gen")
    @SequenceGenerator(name = "picture_gen", sequenceName = "picture_id_seq", allocationSize = 1)
	@Column(name = "picture_profile_id")    
	private int id;

	    @Lob
	    @Column(name = "picture_data", length = 2000000, columnDefinition = "BLOB")
	    private byte[] base64;

	    @OneToOne
		@JsonBackReference
	    @JoinColumn(name = "CV_id")
	    private CVTemplate cvTemplate;
	    
	    @Column(name = "type")
	    private String type;
	    
	    public ProfilePicture() {
		}
	    
	    public ProfilePicture(CVTemplate cvTemplate) {
			super();
			this.cvTemplate = cvTemplate;
		}
	    
	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }

	    public byte[] getBase64() {
	        return base64;
	    }

	    public void setBase64(String base64) {
	        this.base64 = Base64.getDecoder().decode(base64);
	    }

	    public CVTemplate getCvTemplate() {
	        return cvTemplate;
	    }

	    public void setCvTemplate(CVTemplate cvTemplate) {
	        this.cvTemplate = cvTemplate;
	    }

	    public String getType() {
	        return type;
	    }

	    public void setType(String type) {
	        this.type = type;
	    }
	}


