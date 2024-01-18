package com.fdmgroup.CVGenerator.model;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.poi.util.Units;
import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.TextAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fdmgroup.CVGenerator.model.enums.Location;
import com.fdmgroup.CVGenerator.model.enums.Stream;

import fr.opensagres.poi.xwpf.converter.pdf.PdfConverter;
import fr.opensagres.poi.xwpf.converter.pdf.PdfOptions;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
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
	private Stream stream;;

	@OneToOne(cascade = CascadeType.ALL)
	@JsonManagedReference
	@JoinColumn(name = "picture_profile_id")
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

	public CVTemplate(String firstName, String lastName, Location location, Stream stream,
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

	public byte[] generateDocument(String format) throws IOException {
		if ("Word".equals(format)) {
			return generateWord();
		} else if ("PDF".equals(format)) {
			return generatePDF();
		}
	
		// Handle unsupported format or other cases
		throw new IllegalArgumentException("Unsupported document format: " + format);
	}
	
	public byte[] generateWord() throws IOException {
        String streamAndLocation = String.format("%s_%s", this.stream, this.location);
        // Create a ByteArrayOutputStream to store the document as bytes
        try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
            // FOR NOW GENERATES ONLY INTERNATIONAL
            try (InputStream inputStream = chooseTemplate(streamAndLocation)) {
                XWPFDocument doc = new XWPFDocument(inputStream);

                boolean rowShouldbreak = false;

                for (XWPFTable tbl : doc.getTables()) {
                    rowLoop: for (int i = 0; i < tbl.getRows().size(); i++) {
                        XWPFTableRow row = tbl.getRows().get(i);

                        for (XWPFTableCell cell : row.getTableCells()) {
                            for (int j = 0; j < cell.getParagraphs().size(); j++) {
                                XWPFParagraph paragraph = cell.getParagraphs().get(j);

                                rowShouldbreak = checkParagraphForAction(paragraph, cell, row, tbl, rowShouldbreak);

                                if (rowShouldbreak) {
                                    rowShouldbreak = false;
                                    i--;
                                    continue rowLoop;
                                }
                            }
                        }
                    }
                }
                doc.write(byteArrayOutputStream); //save the document to the ByteArrayOutputStream
                doc.close();
            }
            return byteArrayOutputStream.toByteArray();
        }
    }

	private InputStream chooseTemplate (String streamAndLocation) {
		InputStream filePathInput = null;

		switch (streamAndLocation) {
		case "TECHNICAL_INTERNATIONAL":
			filePathInput = getClass().getClassLoader().getResourceAsStream("files/templates/template_technical.docx");
			break;
		case "BUSINESS_INTERNATIONAL":
			filePathInput = getClass().getClassLoader().getResourceAsStream("files/templates/template_business.docx");
			break;
		case "TECHNICAL_GERMANY":
			// for now it generates international
			filePathInput = getClass().getClassLoader().getResourceAsStream("files/templates/template_technical.docx");
			break;
		case "BUSINESS_GERMANY":
			// for now it generates international
			filePathInput = getClass().getClassLoader().getResourceAsStream("files/templates/template_business.docx");
			break;
		case "TECHNICAL_POLAND":
			// for now it generates international
			filePathInput = getClass().getClassLoader().getResourceAsStream("files/templates/template_technical.docx");
			break;
		case "BUSINESS_POLAND":
			// for now it generates international
			filePathInput = getClass().getClassLoader().getResourceAsStream("files/templates/template_business.docx");
			break;
		default:
			filePathInput = getClass().getClassLoader().getResourceAsStream("files/templates/template_technical.docx");
		}

		return filePathInput;
	}

	private void saveFile(File filePath, XWPFDocument doc) throws IOException {
		try (FileOutputStream out = new FileOutputStream(filePath)) {
			doc.write(out);
		}
	}

	private boolean checkParagraphForAction(XWPFParagraph paragraph, XWPFTableCell cell, XWPFTableRow row,
			XWPFTable tbl, boolean rowShouldbreak) {

		int experiencesSize = this.getExperience().size();
		int educationSize = this.getEducation().size();
		int competencesSize = this.getCompetence().size();
		int certificatesSize = this.getCertificate().size();
		int languagesSize = this.getLanguage().size();
		int interestSize = this.getInterest().size();

		String paragraphText = paragraph.getText();

		// REGEX pattern and matcher
		Pattern pattern;
		Matcher matcher;

		// picture:
		if (paragraphText.contains("Picture_1")) {
			replaceTextInParagraph("Picture_1", "", paragraph);
						
			try {
				XWPFRun run = paragraph.createRun();
				
				InputStream inputStreamFromDatabase = new ByteArrayInputStream(this.profilePicture.getBase64());
				
				int imageType = XWPFDocument.PICTURE_TYPE_JPEG;

				int width = 127;
				int height = 118;

				run.addPicture(inputStreamFromDatabase, imageType, "Profile Picture", Units.toEMU(width), Units.toEMU(height));
				paragraph.setAlignment(ParagraphAlignment.CENTER);
			} catch (Exception e) {
				System.out.println("ERROR IN PICTURE ADDING");
			}
		}
		
		// name
		if (paragraphText.contains("Firstname")) {
			replaceTextInParagraph("Firstname", this.getFirstName(), paragraph);
		}

		if (paragraphText.contains("Lastname")) {
			replaceTextInParagraph("Lastname", this.getLastName(), paragraph);
		}

		// Experience
		pattern = Pattern.compile("ExperienceTitle_(\\d)");
		matcher = pattern.matcher(paragraphText);
		if (matcher.lookingAt()) {
			int expirienceKey = Integer.parseInt(matcher.group(1));
			if (experiencesSize >= expirienceKey) {
				replaceTextInParagraph(matcher.group(), this.getExperience().get(expirienceKey - 1).getJobTitle(),
						paragraph);
			} else {
				int indexOfrow = tbl.getRows().indexOf(row);
				tbl.removeRow(indexOfrow);
				rowShouldbreak = true;
				return rowShouldbreak;
			}
		}

		pattern = Pattern.compile("Company_(\\d)");
		matcher = pattern.matcher(paragraphText);
		if (matcher.lookingAt()) {
			int expirienceKey = Integer.parseInt(matcher.group(1));
			if (experiencesSize >= expirienceKey) {
				replaceTextInParagraph(matcher.group(), this.getExperience().get(expirienceKey - 1).getCompanyName(),
						paragraph);
			} else {
				int indexOfrow = tbl.getRows().indexOf(row);
				tbl.removeRow(indexOfrow);
				rowShouldbreak = true;
				return rowShouldbreak;
			}
		}

		pattern = Pattern.compile(".*(ExperienceLocation_(\\d))");
		matcher = pattern.matcher(paragraphText);
		if (matcher.lookingAt()) {
			int expirienceKey = Integer.parseInt(matcher.group(2));
			if (experiencesSize >= expirienceKey) {
				replaceTextInParagraph(matcher.group(1), this.getExperience().get(expirienceKey - 1).getCompanyPlace(),
						paragraph);
			} else {
				replaceTextInParagraph(matcher.group(), "", paragraph);
			}
		}

		pattern = Pattern.compile("ExperienceDate_(\\d)");
		matcher = pattern.matcher(paragraphText);
		if (matcher.lookingAt()) {
			int expirienceKey = Integer.parseInt(matcher.group(1));
			if (experiencesSize >= expirienceKey) {
				replaceTextInParagraph(matcher.group(), this.getExperience().get(expirienceKey - 1).getStartDate() + "-"
						+ this.getExperience().get(expirienceKey - 1).getEndDate(), paragraph);
			} else {
				replaceTextInParagraph(matcher.group(), "", paragraph);
			}
		}

		// Experience bullet points
		pattern = Pattern.compile("Experience_(\\d)_(\\d)");
		matcher = pattern.matcher(paragraphText);
		if (matcher.lookingAt()) {
			int expirienceKey = Integer.parseInt(matcher.group(1));
			int keySkillKey = Integer.parseInt(matcher.group(2));
			if (experiencesSize >= expirienceKey
					&& this.getExperience().get(expirienceKey - 1).getPositionsFeatures().size() >= keySkillKey) {
				replaceTextInParagraph(matcher.group(),
						this.getExperience().get(expirienceKey - 1).getPositionsFeatures().get(keySkillKey - 1),
						paragraph);
			} else if (keySkillKey == 1) {
				int indexOfrow = tbl.getRows().indexOf(row);
				tbl.removeRow(indexOfrow);
				tbl.removeRow(indexOfrow);
				rowShouldbreak = true;
				return rowShouldbreak;
			} else {
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				return true;
			}
		}

		// Education
		pattern = Pattern.compile("EducationTitle_(\\d)");
		matcher = pattern.matcher(paragraphText);
		if (matcher.lookingAt()) {
			int educationKey = Integer.parseInt(matcher.group(1));
			if (educationSize >= educationKey) {
				replaceTextInParagraph(matcher.group(), this.getEducation().get(educationKey - 1).getStudyTitle(),
						paragraph);
			} else {
				int indexOfrow = tbl.getRows().indexOf(row);
				tbl.removeRow(indexOfrow);
				rowShouldbreak = true;
				return rowShouldbreak;
			}
		}

		pattern = Pattern.compile("University_(\\d)");
		matcher = pattern.matcher(paragraphText);
		if (matcher.lookingAt()) {
			int educationKey = Integer.parseInt(matcher.group(1));
			if (educationSize >= educationKey) {
				replaceTextInParagraph(matcher.group(), this.getEducation().get(educationKey - 1).getUniversityName(),
						paragraph);
			} else {
				int indexOfrow = tbl.getRows().indexOf(row);
				tbl.removeRow(indexOfrow);
				rowShouldbreak = true;
				return rowShouldbreak;
			}
		}

		pattern = Pattern.compile(".*(EducationLocation_(\\d))");
		matcher = pattern.matcher(paragraphText);
		if (matcher.lookingAt()) {
			int educationKey = Integer.parseInt(matcher.group(2));
			if (educationSize >= educationKey) {
				replaceTextInParagraph(matcher.group(1), this.getEducation().get(educationKey - 1).getUniversityPlace(),
						paragraph);
			} else {
				replaceTextInParagraph(matcher.group(), "", paragraph);
			}
		}

		pattern = Pattern.compile("EducationDate_(\\d)");
		matcher = pattern.matcher(paragraphText);
		if (matcher.lookingAt()) {
			int educationKey = Integer.parseInt(matcher.group(1));
			if (educationSize >= educationKey) {
				replaceTextInParagraph(matcher.group(), this.getEducation().get(educationKey - 1).getStartDate() + "-"
						+ this.getEducation().get(educationKey - 1).getEndDate(), paragraph);
			} else {
				replaceTextInParagraph(matcher.group(), "", paragraph);
			}
		}

		// Bullet points for education
		pattern = Pattern.compile("Education_(\\d)_(\\d)");
		matcher = pattern.matcher(paragraphText);
		if (matcher.lookingAt()) {
			int educationKey = Integer.parseInt(matcher.group(1));
			int keyModulesKey = Integer.parseInt(matcher.group(2));

			if (educationSize >= educationKey
					&& this.getEducation().get(educationKey - 1).getKeyModules().size() >= keyModulesKey - 1) {

				if (keyModulesKey == 1) {
					replaceTextInParagraph(matcher.group(), this.getEducation().get(educationKey - 1).getThesisTitle(),
							paragraph);
				} else {
					replaceTextInParagraph(matcher.group(),
							this.getEducation().get(educationKey - 1).getKeyModules().get(keyModulesKey - 2),
							paragraph);
				}
			} else if (keyModulesKey == 1) {
				int indexOfrow = tbl.getRows().indexOf(row);
				tbl.removeRow(indexOfrow);
				rowShouldbreak = true;
				return rowShouldbreak;
			} else {
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				return true;
			}
		}

		// Competences
		pattern = Pattern.compile("Competence_(\\d)");
		matcher = pattern.matcher(paragraphText);
		if (matcher.lookingAt()) {
			if (competencesSize >= Integer.parseInt(matcher.group(1))) {
				replaceTextInParagraph(matcher.group(),
						this.getCompetence().get(Integer.parseInt(matcher.group(1)) - 1).getCompetenceName(),
						paragraph);
			} else {
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				return true;
			}
		}

		// Certificates
		pattern = Pattern.compile("Certificate_(\\d)");
		matcher = pattern.matcher(paragraphText);
		if (matcher.lookingAt()) {
			if (certificatesSize >= Integer.parseInt(matcher.group(1))) {
				replaceTextInParagraph(matcher.group(),
						this.getCertificate().get(Integer.parseInt(matcher.group(1)) - 1).getCertificateName(),
						paragraph);
			} else {
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				return true;
			}
		}

		// Languages
		pattern = Pattern.compile("NiveauLanguage_(\\d)");
		matcher = pattern.matcher(paragraphText);
		if (matcher.lookingAt()) {
			if (languagesSize >= Integer.parseInt(matcher.group(1))) {
				replaceTextInParagraph(matcher.group(),
						this.getLanguage().get(Integer.parseInt(matcher.group(1)) - 1).getLanguageType() + ": "
								+ this.getLanguage().get(Integer.parseInt(matcher.group(1)) - 1).getLanguageLevel(),
						paragraph);
			} else {
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				return true;
			}
		}

		// Interests
		pattern = Pattern.compile("Interest_(\\d)");
		matcher = pattern.matcher(paragraphText);
		if (matcher.lookingAt()) {
			if (interestSize >= Integer.parseInt(matcher.group(1))) {
				replaceTextInParagraph(matcher.group(),
						this.getInterest().get(Integer.parseInt(matcher.group(1)) - 1).getInterestName(), paragraph);
			} else {
				cell.removeParagraph(cell.getParagraphs().indexOf(paragraph));
				return true;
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
			if (key.matches("EducationDate_\\d") || key.matches("ExperienceDate_\\d") || key.matches("Firstname")
					|| key.matches("Lastname") || key.matches("ExperienceTitle_\\d")
					|| key.matches("EducationTitle_\\d")) {
				newRun.setBold(true);
			}

		}
	}

	public byte[] generatePDF() throws IOException {
		String streamAndLocation = String.format("%s_%s", this.stream, this.location);
        // Create a ByteArrayOutputStream to store the document as bytes
        try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
            // FOR NOW GENERATES ONLY INTERNATIONAL
            try (InputStream inputStream = chooseTemplate(streamAndLocation)) {
                XWPFDocument doc = new XWPFDocument(inputStream);

                boolean rowShouldbreak = false;

                for (XWPFTable tbl : doc.getTables()) {
                    rowLoop: for (int i = 0; i < tbl.getRows().size(); i++) {
                        XWPFTableRow row = tbl.getRows().get(i);

                        for (XWPFTableCell cell : row.getTableCells()) {
                            for (int j = 0; j < cell.getParagraphs().size(); j++) {
                                XWPFParagraph paragraph = cell.getParagraphs().get(j);

                                rowShouldbreak = checkParagraphForAction(paragraph, cell, row, tbl, rowShouldbreak);

                                if (rowShouldbreak) {
                                    rowShouldbreak = false;
                                    i--;
                                    continue rowLoop;
                                }
                            }
                        }
                    }
                }
                //the generated word document is converted to a pdf file and written to the ByteArrayOutputStream
                PdfOptions pdfOptions = PdfOptions.create(); 
                PdfConverter.getInstance().convert(doc, byteArrayOutputStream, pdfOptions); //save the document to the ByteArrayOutputStream
                doc.close();
            }
            return byteArrayOutputStream.toByteArray();
        }
		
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

	// public byte[] getProfilePicture() {
	// return profilePicture;
	// }
	//
	// public void setProfilePicture(byte[] profilePicture) {
	// this.profilePicture = profilePicture;
	// }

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
