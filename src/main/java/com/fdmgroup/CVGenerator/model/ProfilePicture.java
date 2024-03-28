package com.fdmgroup.CVGenerator.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "profile_pictures")

public class ProfilePicture {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "profile_picture_id_gen")
	@SequenceGenerator(name = "profile_picture_id_gen", sequenceName = "profile_picture_id_seq", allocationSize = 1)
	@Column(name = "profile_picture_id")
	private int id;
	
	@Column(name = "file_name", nullable = false)
	private String fileName;
	
	@Column(name = "file_type", nullable = false)
	private String fileType;

	@Lob
	@Column(name = "image_data", columnDefinition = "LONGBLOB", nullable = false)
	private byte[] imageData;

	
	public ProfilePicture(String fileName, String fileType, byte[] imageData) {
		this.fileName = fileName;
		this.fileType = fileType;
		this.imageData = imageData;
	}

}
