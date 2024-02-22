package com.fdmgroup.CVGenerator.model;

import java.util.Base64;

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


@Getter
@NoArgsConstructor
@Entity
@Table(name = "profile_pictures")

public class ProfilePicture {
	
	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "picture_id_gen")
    @SequenceGenerator(name = "picture_id_gen", sequenceName = "picture_id_seq", allocationSize = 1)
	@Column(name = "picture_profile_id")    
	private int id;
	
    @Lob
    @Column(name = "picture_data", length = 2000000, columnDefinition = "BLOB")
    private byte[] base64;

	
    public ProfilePicture(byte[] base64) {
		this.base64 = base64;
	}
    
    
    public void setId(int id) {
        this.id = id;
    }

    public void setBase64(String base64) {
        this.base64 = Base64.getDecoder().decode(base64);
    }

}
