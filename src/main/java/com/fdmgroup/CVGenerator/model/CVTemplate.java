package com.fdmgroup.CVGenerator.model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.UnderlinePatterns;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "CV_Template")
public class CVTemplate {

	@Id
	@SequenceGenerator(name = "CVTemplate_id_gen", sequenceName = "CVTemplate_id_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CVTemplate_id_gen")
	@Column(name = "CV_id")
	private int id;

	@NotBlank(message = "provide first name")
	@Size(min = 2, max = 64, message = "First name must have 2-64 characters")
	@Column(name = "first_name", nullable = false)
	private String firstName;

	@NotBlank(message = "provide last name")
	@Size(min = 2, max = 64, message = "Last name must have 2-64 characters")
	@Column(name = "last_name", nullable = false)
	private String lastName;
	
	@NotNull(message = "provide location")
	@Column(name = "location", nullable = false)
	@Enumerated(EnumType.STRING)
	private Location location;

	@NotNull(message = "provide stream")
	@Column(name = "stream", nullable = false)
	@Enumerated(EnumType.STRING)
	private Stream stream;
	
//	@Column(name = "fdm_training")
//	@Enumerated(EnumType.STRING)
//	private FDMTrainingSet fdmTraining;

	@NotBlank(message = "provide a profile text")
	@Size(min = 2, max = 1024, message = "Profile text must have 2-1024 characters")
	@Column(name = "profile")
	private String profileText;
	
	@Lob
	@Column(name = "profile_picture")
	private byte[] profilePicture;

	@OneToMany(mappedBy = "cvTemplate", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<Experience> experience;

	@OneToMany(mappedBy = "cvTemplate", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<Education> education;
	
	@OneToMany(mappedBy = "cvTemplate", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<Competence> competence;
	
	@OneToMany(mappedBy = "cvTemplate", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<Certificate> certificate;
	
	@OneToMany(mappedBy = "cvTemplate", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<Language> language;
	
	@OneToMany(mappedBy = "cvTemplate", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<Interest> interest;
	
	@OneToMany(mappedBy = "cvTemplate", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<Hobby> hobby;
	
	public CVTemplate() {
	}

	public CVTemplate(
			String firstName, String lastName, Location location, Stream stream, String profileText,
			byte[] profilePicture, List<Experience> experience, List<Education> education,
			List<Competence> competence, List<Certificate> certificate, List<Language> language,
			List<Interest> interest, List<Hobby> hobby) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.location = location;
		this.stream = stream;
		this.profileText = profileText;
		this.profilePicture = profilePicture;
		this.experience = experience;
		this.education = education;
		this.competence = competence;
		this.certificate = certificate;
		this.language = language;
		this.interest = interest;
		this.hobby = hobby;
	
	}

	public void generateWord() throws IOException {

		String filePathInput = getClass().getClassLoader().getResource("files/templates/template_technical.docx")
				.getPath();

		// The Path to the fileoutput is not correctly implemented yet and is an
		// absolute path.
		// You probably want to change that to a working location on your machine
		// because this is were the CV will be placed.
		File fileOutput = new File("D:\\technical_CV" + this.firstName + ".docx");
		fileOutput.createNewFile();

		try (FileInputStream inputStream = new FileInputStream(filePathInput)) {
			XWPFDocument doc = new XWPFDocument(inputStream);

			for (XWPFTable tbl : doc.getTables()) {
				for (XWPFTableRow row : tbl.getRows()) {
					for (XWPFTableCell cell : row.getTableCells()) {
						for (XWPFParagraph paragraph : cell.getParagraphs()) {

							checkParagraphForAction(paragraph);

						}
					}
				}
			}

			saveFile(fileOutput, doc);
			doc.close();
		}

	}

	private void saveFile(File filePath, XWPFDocument doc) throws IOException {
		try (FileOutputStream out = new FileOutputStream(filePath)) {
			doc.write(out);
		}
	}

	private void checkParagraphForAction(XWPFParagraph paragraph) {

		String paragraphText = paragraph.getText();

		// name
		if (paragraphText.contains("Firstname")) {
			replaceTextInParagraph("Firstname", this.getFirstName(), paragraph);
		}

		if (paragraphText.contains("Lastname")) {
			replaceTextInParagraph("Lastname", this.getLastName(), paragraph);
		}

		// Experience
		if (paragraphText.contains("ExperienceTitle_1")) {
			replaceTextInParagraph("ExperienceTitle_1", this.getExperience().get(0).getJobTitle(), paragraph);
		}

		if (paragraphText.contains("Company_1")) {
			replaceTextInParagraph("Company_1", this.getExperience().get(0).getCompanyName(), paragraph);
		}

		if (paragraphText.contains("Location_1")) {
			replaceTextInParagraph("Location_1", this.getExperience().get(0).getCompanyPlace(), paragraph);
		}

		if (paragraphText.contains("ExperienceDate_1")) {
			replaceTextInParagraph("ExperienceDate_1", this.getExperience().get(0).getStartDate()+"-"+this.getExperience().get(0).getEndDate(), paragraph);
		}

		if (paragraphText.contains("Experience_1_1")) {
			replaceTextInParagraph("Experience_1_1", this.getExperience().get(0).getPositionsFeatures().get(0), paragraph);
		}

		if (paragraphText.contains("Experience_1_2")) {
			replaceTextInParagraph("Experience_1_2", this.getExperience().get(0).getPositionsFeatures().get(1), paragraph);
		}

//		if (paragraphText.contains("Experience_1_3")) {
//			replaceTextInParagraph("Experience_1_3", this.getExperience().get(0).getPositionsFeatures().get(2), paragraph);
//		}
//
//		if (paragraphText.contains("ExperienceTitle_2")) {
//			replaceTextInParagraph("ExperienceTitle_2", this.getExperience().get(1).getPosition(), paragraph);
//		}
//
//		if (paragraphText.contains("Company_2")) {
//			replaceTextInParagraph("Company_2", this.getExperience().get(1).getCompanyName(), paragraph);
//		}
//
//		if (paragraphText.contains("Location_2")) {
//			replaceTextInParagraph("Location_2", this.getExperience().get(1).getCompanyPlace(), paragraph);
//		}
//
//		if (paragraphText.contains("ExperienceDate_2")) {
//			replaceTextInParagraph("ExperienceDate_1", this.getExperience().get(1).getStartDate()+"-"+this.getExperience().get(1).getEndDate(), paragraph);
//		}
//
//		if (paragraphText.contains("Experience_2_1")) {
//			replaceTextInParagraph("Experience_2_1", this.getExperience().get(1).getPositionsFeatures().get(0), paragraph);
//		}
//
//		if (paragraphText.contains("Experience_2_2")) {
//			replaceTextInParagraph("Experience_2_2", this.getExperience().get(1).getPositionsFeatures().get(1), paragraph);
//		}
//
//		if (paragraphText.contains("Experience_2_3")) {
//			replaceTextInParagraph("Experience_2_3", this.getExperience().get(1).getPositionsFeatures().get(2), paragraph);
//		}

		if (paragraphText.contains("ExperienceTitle_3")) {

		}

		if (paragraphText.contains("Company_3")) {

		}

		if (paragraphText.contains("Location_3")) {

		}

		if (paragraphText.contains("ExperienceDate_3")) {

		}

		if (paragraphText.contains("Experience_3_1")) {

		}

		if (paragraphText.contains("Experience_3_2")) {

		}

		if (paragraphText.contains("Experience_3_3")) {

		}

		// Education
		if (paragraphText.contains("EducationTitle_1")) {
			replaceTextInParagraph("EducationTitle_1", this.getEducation().get(0).getStudyTitle(), paragraph);
		}

		if (paragraphText.contains("University_1")) {
			replaceTextInParagraph("University_1", this.getEducation().get(0).getUniversityName(), paragraph);
		}

		if (paragraphText.contains("Location_1")) {
			replaceTextInParagraph("Location_1", this.getEducation().get(0).getUniversityPlace(), paragraph);
		}

		if (paragraphText.contains("EducationDate_1")) {
			replaceTextInParagraph("EducationDate_1", this.getEducation().get(0).getStartDate()+"-"+this.getEducation().get(0).getEndDate(), paragraph);
		}

		if (paragraphText.contains("Education_1_1")) {
			replaceTextInParagraph("Education_1_1", this.getEducation().get(0).getThesisTitle(), paragraph);
		}

		if (paragraphText.contains("Education_1_2")) {
			replaceTextInParagraph("Education_1_2", this.getEducation().get(0).getKeyModules().get(0), paragraph);
		}

		if (paragraphText.contains("Education_1_3")) {
			replaceTextInParagraph("Education_1_3", this.getEducation().get(0).getKeyModules().get(1), paragraph);
		}

		if (paragraphText.contains("EducationTitle_2")) {

		}

		if (paragraphText.contains("University_2")) {

		}

		if (paragraphText.contains("Location_2")) {

		}

		if (paragraphText.contains("EducationDate_2")) {

		}

		if (paragraphText.contains("Education_2_1")) {

		}

		if (paragraphText.contains("Education_2_2")) {

		}

		if (paragraphText.contains("Education_2_3")) {

		}

		// Compentences
		if (paragraphText.contains("Competence_1")) {
			replaceTextInParagraph("Competence_1", this.getCompetence().get(0).getCompetenceName(), paragraph);
		}

		if (paragraphText.contains("Competence_2")) {
			replaceTextInParagraph("Competence_2", this.getCompetence().get(1).getCompetenceName(), paragraph);
		}

		if (paragraphText.contains("Competence_3")) {
			replaceTextInParagraph("Competence_3", this.getCompetence().get(2).getCompetenceName(), paragraph);
		}

		if (paragraphText.contains("Competence_4")) {
			replaceTextInParagraph("Competence_4", this.getCompetence().get(3).getCompetenceName(), paragraph);
		}

		// Certificates
		if (paragraphText.contains("Certificate_1")) {
			replaceTextInParagraph("Certificate_1", this.getCertificate().get(0).getCertificateName(), paragraph);
		}
		if (paragraphText.contains("Certificate_2")) {
			replaceTextInParagraph("Certificate_2", this.getCompetence().get(1).getCompetenceName(), paragraph);
		}
		if (paragraphText.contains("Certificate_3")) {
			replaceTextInParagraph("Certificate_3", this.getCompetence().get(2).getCompetenceName(), paragraph);
		}
		if (paragraphText.contains("Certificate_4")) {
			replaceTextInParagraph("Certificate_4", this.getCompetence().get(3).getCompetenceName(), paragraph);
		}

		// Languages
		//Method get getLanguageLevel also missing
		if (paragraphText.contains("NiveauLanguage_1")) {
			replaceTextInParagraph("NiveauLanguage_1", this.getLanguage().get(0).getLanguageType()+": "+this.getLanguage().get(0).getLanguageLevel(), paragraph);
		}
		if (paragraphText.contains("NiveauLanguage_2")) {
			replaceTextInParagraph("NiveauLanguage_2", this.getLanguage().get(1).getLanguageType()+": "+this.getLanguage().get(1).getLanguageLevel(), paragraph);
		}
		if (paragraphText.contains("NiveauLanguage_3")) {
			replaceTextInParagraph("NiveauLanguage_3", this.getLanguage().get(2).getLanguageType()+": "+this.getLanguage().get(2).getLanguageLevel(), paragraph);
		}
		if (paragraphText.contains("NiveauLanguage_4")) {
			replaceTextInParagraph("NiveauLanguage_4", this.getLanguage().get(3).getLanguageType()+": "+this.getLanguage().get(3).getLanguageLevel(), paragraph);
		}

		// Interests and Hobbies
		if (paragraphText.contains("Interest_1")) {
			replaceTextInParagraph("Interest_1", this.getInterest().get(0).getInterestName(), paragraph);
		}
		if (paragraphText.contains("Interest_2")) {
			replaceTextInParagraph("Interest_2", this.getInterest().get(1).getInterestName(), paragraph);
		}
//		if (paragraphText.contains("Interest_3")) {
//			replaceTextInParagraph("Interest_3", this.getInterest().get(2).getInterestName(), paragraph);
//		}
//		if (paragraphText.contains("Interest_4")) {
//			replaceTextInParagraph("Interest_4", this.getInterest().get(3).getInterestName(), paragraph);
//		}
	}

	private void replaceTextInParagraph(String key, String content, XWPFParagraph paragraph) {
		String paragraphText = paragraph.getParagraphText();
		if (paragraphText.contains(key)) {
			String updatedParagraphText = paragraphText.replace(key, content);
			while (paragraph.getRuns().size() > 0) {
				paragraph.removeRun(0);
			}
			XWPFRun newRun = paragraph.createRun();
			newRun.setText(updatedParagraphText);

		}
	}

	public void generatePDF() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public Location getLocation() {
		return location;
	}

	public void setLocation(Location location) {
		this.location = location;
	}

	public Stream getStream() {
		return stream;
	}

	public void setStream(Stream stream) {
		this.stream = stream;
	}

	public String getProfileText() {
		return profileText;
	}

	public void setProfileText(String profileText) {
		this.profileText = profileText;
	}

	public byte[] getProfilePicture() {
		return profilePicture;
	}

	public void setProfilePicture(byte[] profilePicture) {
		this.profilePicture = profilePicture;
	}

	public List<Experience> getExperience() {
		return experience;
	}

	public void setExperience(List<Experience> experience) {
		this.experience = experience;
	}

	public List<Education> getEducation() {
		return education;
	}

	public void setEducation(List<Education> education) {
		this.education = education;
	}

	public List<Competence> getCompetence() {
		return competence;
	}

	public void setCompetence(List<Competence> competence) {
		this.competence = competence;
	}

	public List<Certificate> getCertificate() {
		return certificate;
	}

	public void setCertificate(List<Certificate> certificate) {
		this.certificate = certificate;
	}

	public List<Language> getLanguage() {
		return language;
	}

	public void setLanguage(List<Language> language) {
		this.language = language;
	}

	public List<Interest> getInterest() {
		return interest;
	}

	public void setInterest(List<Interest> interest) {
		this.interest = interest;
	}

	public List<Hobby> getHobby() {
		return hobby;
	}

	public void setHobby(List<Hobby> hobby) {
		this.hobby = hobby;
	}

	@Override
	public String toString() {
		return "CVTemplate [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + "]";
	}

}


