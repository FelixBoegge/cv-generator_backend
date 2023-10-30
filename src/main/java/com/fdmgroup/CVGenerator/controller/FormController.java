package com.fdmgroup.CVGenerator.controller;

import org.springframework.stereotype.Controller;

import com.fdmgroup.CVGenerator.service.CVTemplateService;
import com.fdmgroup.CVGenerator.service.EducationService;
import com.fdmgroup.CVGenerator.service.ExperienceService;
import com.fdmgroup.CVGenerator.service.FDMTrainingService;
import com.fdmgroup.CVGenerator.service.SkillSetService;

@Controller
public class FormController {
	
	private EducationService educationService;
	private ExperienceService experiencesSerivice;
	private FDMTrainingService fdmTrainingSerivce;
	private SkillSetService skillSetService;
	private CVTemplateService cvTemplateService;
	
	
	public FormController(EducationService educationService, ExperienceService experiencesSerivice,
			FDMTrainingService fdmTrainingSerivce, SkillSetService skillSetService,
			CVTemplateService cvTemplateService) {
		this.educationService = educationService;
		this.experiencesSerivice = experiencesSerivice;
		this.fdmTrainingSerivce = fdmTrainingSerivce;
		this.skillSetService = skillSetService;
		this.cvTemplateService = cvTemplateService;
	}
	


}
