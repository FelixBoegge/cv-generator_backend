package com.fdmgroup.CVGenerator.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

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

@Entity
@Table(name = "profile_pictures")
public class ProfilePicture {
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "picture_gen")
    @SequenceGenerator(name = "picture_gen", sequenceName = "picture_id_seq", allocationSize = 1)
	@Column(name = "picture_profile_id")    
	private int id;

	    @Lob
	    @Column(name = "picture_data", length = 2000000)
	    @JsonIgnore
	    private byte[] data;
	    // Image data in the form of a byte array

	    @OneToOne
	    @JoinColumn(name = "CV_id")
	    @JsonBackReference
	    private CVTemplate cvTemplate;
	    
	    @Column(name = "type")
	    private String type;
	    // Image type (e.g. image/jpeg, image/png)
	    
	    public ProfilePicture() {
		}

	    public ProfilePicture(byte[] data, CVTemplate cvTemplate, String type) {
			super();
			this.data = data;
			this.cvTemplate = cvTemplate;
			this.type = type;
		}
	    
//		public ProfilePicture(byte[] data) {
//			super();
//			this.data = data;
//		}

		public int getId() {
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public String getType() {
			return type;
		}

		public void setType(String type) {
			this.type = type;
		}

		public byte[] getData() {
			return data;
		}

		public void setData(byte[] data) {
			this.data = data;
		}

		public CVTemplate getCvTemplate() {
			return cvTemplate;
		}

		public void setCvTemplate(CVTemplate cvTemplate) {
			this.cvTemplate = cvTemplate;
		}
	    
	    
}


