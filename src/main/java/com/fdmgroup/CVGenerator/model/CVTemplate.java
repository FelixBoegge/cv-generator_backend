package com.fdmgroup.CVGenerator.model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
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
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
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
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "picture_profile_id")
    @JsonManagedReference
    private ProfilePicture profilePicture;
	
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
	
	public CVTemplate() {
	}

	public CVTemplate(
			String firstName, String lastName, Location location, Stream stream,
			ProfilePicture profilePicture, List<Experience> experience, List<Education> education,
			List<Competence> competence, List<Certificate> certificate, List<Language> language,
			List<Interest> interest) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.location = location;
		this.stream = stream;
		this.profilePicture = profilePicture;
		this.experience = experience;
		this.education = education;
		this.competence = competence;
		this.certificate = certificate;
		this.language = language;
		this.interest = interest;
	}

	public void generateWord() throws IOException {

		String filePathInput = getClass().getClassLoader().getResource("files/templates/template_technical.docx")
				.getPath();

		// fileOutput will create a new directory "CV" in your home directory if it not already exists.
		// All generated CV will be put there.
		Files.createDirectories(Paths.get(System.getProperty("user.home")+"\\CV"));
		File fileOutput = new File(System.getProperty("user.home") + "\\CV\\CV_" + this.firstName + ".docx");
		fileOutput.createNewFile();

		try (FileInputStream inputStream = new FileInputStream(filePathInput)) {
			XWPFDocument doc = new XWPFDocument(inputStream);

			boolean rowShouldbreak = false;
			
			boolean bulletPointWasRemoved = false;
			
			for (XWPFTable tbl : doc.getTables()) {
				
					stuff:
					for (int i = 0; i < tbl.getRows().size(); i++) {
					
						XWPFTableRow row = tbl.getRows().get(i);
						
						
					for (XWPFTableCell cell : row.getTableCells()) {
							for (int j = 0; j < cell.getParagraphs().size(); j++) {
								XWPFParagraph paragraph = cell.getParagraphs().get(j);
							

							rowShouldbreak = checkParagraphForAction(paragraph, cell, row, tbl, rowShouldbreak, bulletPointWasRemoved);
							
							if(bulletPointWasRemoved) {
								j--;
							}
							
							if(rowShouldbreak) {
								rowShouldbreak = false;
								i--;
								continue stuff;
							}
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

	private boolean checkParagraphForAction(XWPFParagraph paragraph, XWPFTableCell cell, XWPFTableRow row, XWPFTable tbl, boolean rowShouldbreak, boolean bulletPointWasRemoved) {
		
		int experiencesSize = this.getExperience().size();
		int educationSize = this.getEducation().size();
		int competencesSize = this.getCompetence().size();
		int certificatesSize = this.getCertificate().size();
		int languagesSize = this.getLanguage().size();
		int interestSize = this.getInterest().size();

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

		if (paragraphText.contains("ExperienceLocation_1")) {
			replaceTextInParagraph("ExperienceLocation_1", this.getExperience().get(0).getCompanyPlace(), paragraph);
		}

		if (paragraphText.contains("ExperienceDate_1")) {
			replaceTextInParagraph("ExperienceDate_1", this.getExperience().get(0).getStartDate()+"-"+this.getExperience().get(0).getEndDate(), paragraph);
		}

		if (paragraphText.contains("Experience_1_1")) {
			if(this.getExperience().get(0).getPositionsFeatures().size()>=1) {
				replaceTextInParagraph("Experience_1_1", this.getExperience().get(0).getPositionsFeatures().get(0), paragraph);
			}else {
				replaceTextInParagraph("Experience_1_1", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}

		if (paragraphText.contains("Experience_1_2")) {
			if(this.getExperience().get(0).getPositionsFeatures().size()>=2) {
				replaceTextInParagraph("Experience_1_2", this.getExperience().get(0).getPositionsFeatures().get(1), paragraph);
			}else {
				//replaceTextInParagraph("Experience_1_2", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}

		if (paragraphText.contains("Experience_1_3")) {
			if(this.getExperience().get(0).getPositionsFeatures().size()>=3) {
				replaceTextInParagraph("Experience_1_3", this.getExperience().get(0).getPositionsFeatures().get(2), paragraph);
			}else {
				//replaceTextInParagraph("Experience_1_3", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}

		if (paragraphText.contains("ExperienceTitle_2")) {
			if(experiencesSize>=2) {
				replaceTextInParagraph("ExperienceTitle_2", this.getExperience().get(1).getJobTitle(), paragraph);
			}else {
				//replaceTextInParagraph("ExperienceTitle_2", "", paragraph);
				int indexOfrow = tbl.getRows().indexOf(row);
				tbl.removeRow(indexOfrow);
				rowShouldbreak = true;
				return rowShouldbreak;
			}
		}

		if (paragraphText.contains("Company_2")) {
			if(experiencesSize>=2) {
				replaceTextInParagraph("Company_2", this.getExperience().get(1).getCompanyName(), paragraph);
			}else {
				//replaceTextInParagraph("Company_2", "", paragraph);
				int indexOfrow = tbl.getRows().indexOf(row);
				tbl.removeRow(indexOfrow);
				rowShouldbreak = true;
				return rowShouldbreak;
			}
		}

		if (paragraphText.contains("ExperienceLocation_2")) {
			if(experiencesSize>=2) {
				replaceTextInParagraph("ExperienceLocation_2", this.getExperience().get(1).getCompanyPlace(), paragraph);
			}else {
				replaceTextInParagraph("ExperienceLocation_2", "", paragraph);
			}
		}

		if (paragraphText.contains("ExperienceDate_2")) {
			if(experiencesSize>=2) {
				replaceTextInParagraph("ExperienceDate_2", this.getExperience().get(1).getStartDate()+"-"+this.getExperience().get(1).getEndDate(), paragraph);
			}else {
				replaceTextInParagraph("ExperienceDate_2", "", paragraph);
			}
		}

		if (paragraphText.contains("Experience_2_1")) {
			if(experiencesSize>=2 && this.getExperience().get(1).getPositionsFeatures().size()>=1) {
				replaceTextInParagraph("Experience_2_1", this.getExperience().get(1).getPositionsFeatures().get(0), paragraph);
			}else {
				//replaceTextInParagraph("Experience_2_1", "", paragraph);
				int indexOfrow = tbl.getRows().indexOf(row);
				tbl.removeRow(indexOfrow);
				tbl.removeRow(indexOfrow);
				rowShouldbreak = true;
				return rowShouldbreak;
			}
		}

		if (paragraphText.contains("Experience_2_2")) {
			if(experiencesSize>=2 && this.getExperience().get(1).getPositionsFeatures().size()>=2) {
				replaceTextInParagraph("Experience_2_2", this.getExperience().get(1).getPositionsFeatures().get(1), paragraph);
			}else {
				replaceTextInParagraph("Experience_2_2", "", paragraph);
			}
		}

		if (paragraphText.contains("Experience_2_3")) {
			if(experiencesSize>=2 && this.getExperience().get(1).getPositionsFeatures().size()>=3) {
				replaceTextInParagraph("Experience_2_3", this.getExperience().get(1).getPositionsFeatures().get(2), paragraph);
			}else {
				//replaceTextInParagraph("Experience_2_3", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}

		if (paragraphText.contains("ExperienceTitle_3")) {
			if(experiencesSize>=3) {
				replaceTextInParagraph("ExperienceTitle_3", this.getExperience().get(2).getJobTitle(), paragraph);
			}else {
				//replaceTextInParagraph("ExperienceTitle_3", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}

		if (paragraphText.contains("Company_3")) {
			if(experiencesSize>=3) {
				replaceTextInParagraph("Company_3", this.getExperience().get(2).getCompanyName(), paragraph);
			}else {
				//replaceTextInParagraph("Company_3", "", paragraph);
				int indexOfrow = tbl.getRows().indexOf(row);
				tbl.removeRow(indexOfrow);
				rowShouldbreak = true;
				return rowShouldbreak;
			}
		}

		if (paragraphText.contains("ExperienceLocation_3")) {
			if(experiencesSize>=3) {
				replaceTextInParagraph("ExperienceLocation_3", this.getExperience().get(2).getCompanyPlace(), paragraph);
			}else {
				replaceTextInParagraph("ExperienceLocation_3", "", paragraph);
			}
		}

		if (paragraphText.contains("ExperienceDate_3")) {
			if(experiencesSize>=3) {
				replaceTextInParagraph("ExperienceDate_3", this.getExperience().get(2).getStartDate()+"-"+this.getExperience().get(2).getEndDate(), paragraph);
			}else {
				replaceTextInParagraph("ExperienceDate_3", "", paragraph);
			}
		}

		if (paragraphText.contains("Experience_3_1")) {
			if(experiencesSize>=3  && this.getExperience().get(2).getPositionsFeatures().size()>=1) {
				replaceTextInParagraph("Experience_3_1", this.getExperience().get(2).getPositionsFeatures().get(0), paragraph);
			}else {
				//replaceTextInParagraph("Experience_3_1", "", paragraph);
				int indexOfrow = tbl.getRows().indexOf(row);
				tbl.removeRow(indexOfrow);
				tbl.removeRow(indexOfrow);
				rowShouldbreak = true;
				return rowShouldbreak;
			}
		}

		if (paragraphText.contains("Experience_3_2")) {
			if(experiencesSize>=3 && this.getExperience().get(2).getPositionsFeatures().size()>=2) {
				replaceTextInParagraph("Experience_3_2", this.getExperience().get(2).getPositionsFeatures().get(1), paragraph);
			}else {
				//replaceTextInParagraph("Experience_3_2", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}

		if (paragraphText.contains("Experience_3_3")) {
			if(experiencesSize>=3 && this.getExperience().get(2).getPositionsFeatures().size()>=3) {
				replaceTextInParagraph("Experience_3_3", this.getExperience().get(2).getPositionsFeatures().get(2), paragraph);
			}else {
				//replaceTextInParagraph("Experience_3_3", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}

		// Education
		if (paragraphText.contains("EducationTitle_1")) {
			if(educationSize>0) {
				replaceTextInParagraph("EducationTitle_1", this.getEducation().get(0).getStudyTitle(), paragraph);
			}else {
				replaceTextInParagraph("EducationTitle_1", "", paragraph);
			}
		}

		if (paragraphText.contains("University_1")) {
			if(educationSize>0) {
				replaceTextInParagraph("University_1", this.getEducation().get(0).getUniversityName(), paragraph);
			}else {
				replaceTextInParagraph("University_1", "", paragraph);
			}
		}

		if (paragraphText.contains("EducationLocation_1")) {
			if(educationSize>0) {
				replaceTextInParagraph("EducationLocation_1", this.getEducation().get(0).getUniversityPlace(), paragraph);
			}else {
				replaceTextInParagraph("EducationLocation_1", "", paragraph);
			}
		}

		if (paragraphText.contains("EducationDate_1")) {
			if(educationSize>0) {
				replaceTextInParagraph("EducationDate_1", this.getEducation().get(0).getStartDate()+"-"+this.getEducation().get(0).getEndDate(), paragraph);
			}else {
				replaceTextInParagraph("EducationDate_1", "", paragraph);
			}
		}

		if (paragraphText.contains("Education_1_1")) {
			if(educationSize>0) {
				replaceTextInParagraph("Education_1_1", this.getEducation().get(0).getThesisTitle(), paragraph);
			}else {
				replaceTextInParagraph("EducationDate_1", "", paragraph);
			}
		}

		if (paragraphText.contains("Education_1_2")) {
			if(educationSize>0 && this.getEducation().get(0).getKeyModules().size()>=1) {
				replaceTextInParagraph("Education_1_2", this.getEducation().get(0).getKeyModules().get(0), paragraph);
			}else {
				//replaceTextInParagraph("Education_1_2", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}

		if (paragraphText.contains("Education_1_3")) {
			if(educationSize>0 && this.getEducation().get(0).getKeyModules().size()>=2) {
				replaceTextInParagraph("Education_1_3", this.getEducation().get(0).getKeyModules().get(1), paragraph);
			}else {
				//replaceTextInParagraph("Education_1_3", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}

		if (paragraphText.contains("EducationTitle_2")) {
			if(educationSize>=2) {
				replaceTextInParagraph("EducationTitle_2", this.getEducation().get(1).getStudyTitle(), paragraph);
			}else {
				//replaceTextInParagraph("EducationTitle_2", "", paragraph);
				int indexOfrow = tbl.getRows().indexOf(row);
				tbl.removeRow(indexOfrow);
				rowShouldbreak = true;
				return rowShouldbreak;
			}
		}

		if (paragraphText.contains("University_2")) {
			if(educationSize>=2) {
				replaceTextInParagraph("University_2", this.getEducation().get(0).getUniversityName(), paragraph);
			}else {
				//replaceTextInParagraph("University_2", "", paragraph);
				int indexOfrow = tbl.getRows().indexOf(row);
				tbl.removeRow(indexOfrow);
				rowShouldbreak = true;
				return rowShouldbreak;
			}
		}

		if (paragraphText.contains("EducationLocation_2")) {
			if(educationSize>=2) {
				replaceTextInParagraph("EducationLocation_2", this.getEducation().get(0).getUniversityPlace(), paragraph);
			}else {
				replaceTextInParagraph("EducationLocation_2", "", paragraph);
			}
		}

		if (paragraphText.contains("EducationDate_2")) {
			if(educationSize>=2) {
				replaceTextInParagraph("EducationDate_2", this.getEducation().get(1).getStartDate()+"-"+this.getEducation().get(1).getEndDate(), paragraph);
			}else {
				replaceTextInParagraph("EducationDate_2", "", paragraph);
			}
		}

		if (paragraphText.contains("Education_2_1")) {
			if(educationSize>=2) {
				replaceTextInParagraph("Education_2_1", this.getEducation().get(1).getThesisTitle(), paragraph);
			}else {
				//replaceTextInParagraph("Education_2_1", "", paragraph);
				int indexOfrow = tbl.getRows().indexOf(row);
				tbl.removeRow(indexOfrow);
				rowShouldbreak = true;
				return rowShouldbreak;
			}
		}

		if (paragraphText.contains("Education_2_2")) {
			if(educationSize>=2  && this.getEducation().get(1).getKeyModules().size()>=1) {
				replaceTextInParagraph("Education_2_2", this.getEducation().get(1).getKeyModules().get(0), paragraph);
			}else {
				replaceTextInParagraph("Education_2_2", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}

		if (paragraphText.contains("Education_2_3")) {
			if(educationSize>=2 && this.getEducation().get(1).getKeyModules().size()>=2) {
				replaceTextInParagraph("Education_2_3", this.getEducation().get(1).getKeyModules().get(1), paragraph);
			}else {
				//replaceTextInParagraph("Education_2_3", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}

		// Compentences
		if (paragraphText.contains("Competence_1")) {
			if(competencesSize>=1) {
				replaceTextInParagraph("Competence_1", this.getCompetence().get(0).getCompetenceName(), paragraph);
			}else {
				replaceTextInParagraph("Competence_1", "", paragraph);
			}
		}

		if (paragraphText.contains("Competence_2")) {
			if(competencesSize>=2) {
				replaceTextInParagraph("Competence_2", this.getCompetence().get(1).getCompetenceName(), paragraph);
			}else {
				//replaceTextInParagraph("Competence_2", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}

		if (paragraphText.contains("Competence_3")) {
			if(competencesSize>=3) {
				replaceTextInParagraph("Competence_3", this.getCompetence().get(2).getCompetenceName(), paragraph);
			}else {
				//replaceTextInParagraph("Competence_3", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}

		if (paragraphText.contains("Competence_4")) {
			if(competencesSize>=4) {
				replaceTextInParagraph("Competence_4", this.getCompetence().get(3).getCompetenceName(), paragraph);
			}else {
				//replaceTextInParagraph("Competence_4", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}

		// Certificates
		if (paragraphText.contains("Certificate_1")) {
			if(certificatesSize>=1) {
				replaceTextInParagraph("Certificate_1", this.getCertificate().get(0).getCertificateName(), paragraph);
			}else {
				replaceTextInParagraph("Certificate_1", "", paragraph);
			}
		}
		if (paragraphText.contains("Certificate_2")) {
			if(certificatesSize>=2) {
				replaceTextInParagraph("Certificate_2", this.getCompetence().get(1).getCompetenceName(), paragraph);
			}else {
				//replaceTextInParagraph("Certificate_2", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}
		if (paragraphText.contains("Certificate_3")) {
			if(certificatesSize>=3) {
				replaceTextInParagraph("Certificate_3", this.getCompetence().get(2).getCompetenceName(), paragraph);
			}else {
				//replaceTextInParagraph("Certificate_3", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}
		if (paragraphText.contains("Certificate_4")) {
			if(certificatesSize>=4) {
				replaceTextInParagraph("Certificate_4", this.getCompetence().get(3).getCompetenceName(), paragraph);
			}else {
				//replaceTextInParagraph("Certificate_4", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}

		// Languages
		if (paragraphText.contains("NiveauLanguage_1")) {
			if(languagesSize>=1) {
				replaceTextInParagraph("NiveauLanguage_1", this.getLanguage().get(0).getLanguageType()+": "+this.getLanguage().get(0).getLanguageLevel(), paragraph);
			}else {
				replaceTextInParagraph("NiveauLanguage_1", "", paragraph);
			}
		}
		if (paragraphText.contains("NiveauLanguage_2")) {
			if(languagesSize>=2) {
				replaceTextInParagraph("NiveauLanguage_2", this.getLanguage().get(1).getLanguageType()+": "+this.getLanguage().get(1).getLanguageLevel(), paragraph);
			}else {
				//replaceTextInParagraph("NiveauLanguage_2", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}
		if (paragraphText.contains("NiveauLanguage_3")) {
			if(languagesSize>=3) {
				replaceTextInParagraph("NiveauLanguage_3", this.getLanguage().get(2).getLanguageType()+": "+this.getLanguage().get(2).getLanguageLevel(), paragraph);
			}else {
				//replaceTextInParagraph("NiveauLanguage_3", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}
		if (paragraphText.contains("NiveauLanguage_4")) {
			if(languagesSize>=4) {
				replaceTextInParagraph("NiveauLanguage_4", this.getLanguage().get(3).getLanguageType()+": "+this.getLanguage().get(3).getLanguageLevel(), paragraph);
			}else {
				//replaceTextInParagraph("NiveauLanguage_4", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}

		// Interests
		if (paragraphText.contains("Interest_1")) {
			if(interestSize>=1) {
				replaceTextInParagraph("Interest_1", this.getInterest().get(0).getInterestName(), paragraph);
			}else {
				replaceTextInParagraph("Interest_1", "", paragraph);
			}
		}
		if (paragraphText.contains("Interest_2")) {
			if(interestSize>=2) {
				replaceTextInParagraph("Interest_2", this.getInterest().get(1).getInterestName(), paragraph);
			}else {
				//replaceTextInParagraph("Interest_2", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}
		if (paragraphText.contains("Interest_3")) {
			if(interestSize>=3) {
				replaceTextInParagraph("Interest_3", this.getInterest().get(2).getInterestName(), paragraph);
			}else {
				//replaceTextInParagraph("Interest_3", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}
		if (paragraphText.contains("Interest_4")) {
			if(interestSize>=4) {
				replaceTextInParagraph("Interest_4", this.getInterest().get(3).getInterestName(), paragraph);
			}else {
				//replaceTextInParagraph("Interest_4", "", paragraph);
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				bulletPointWasRemoved = true;
				return bulletPointWasRemoved;
			}
		}
		return false;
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
			if(key.matches("EducationDate_\\d") || key.matches("ExperienceDate_\\d") || key.matches("Firstname") 
					|| key.matches("Lastname") || key.matches("ExperienceTitle_\\d") || key.matches("EducationTitle_\\d")) {
				newRun.setBold(true);
			}
			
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

	public void setProfilePicture(ProfilePicture profilePicture) {
		this.profilePicture = profilePicture;
	}

	public Stream getStream() {
		return stream;
	}

	public ProfilePicture getProfilePicture() {
		return profilePicture;
	}

	public void setStream(Stream stream) {
		this.stream = stream;
	}


//	public byte[] getProfilePicture() {
//		return profilePicture;
//	}
//
//	public void setProfilePicture(byte[] profilePicture) {
//		this.profilePicture = profilePicture;
//	}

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

	@Override
	public String toString() {
		return "CVTemplate [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + "]";
	}

}


