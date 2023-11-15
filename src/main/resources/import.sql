--CV Template
INSERT INTO CV_Template(CV_id, first_name, last_name, location, stream, profile) VALUES (nextval('CVTemplate_id_seq'), 'Felix', 'Bögge', 'GERMANY', 'TECHNICAL', 'That is me and my profile text.');


-- FDM Training
-- INSERT INTO FDM_TRAINING(fdm_training_id, CV_id, name, start_date, end_date) VALUES (nextval('fdmTraining_id_seq'), 1, 'Java Development', '05/2023', '07/2023');
-- 
-- INSERT INTO training_content(fdm_training_id, training_element) VALUES (1, 'Professional Skills');
-- INSERT INTO training_content(fdm_training_id, training_element) VALUES (1, 'SQL');
-- INSERT INTO training_content(fdm_training_id, training_element) VALUES (1, 'UNIX');
-- INSERT INTO training_content(fdm_training_id, training_element) VALUES (1, 'Java Fundamentals');
-- INSERT INTO training_content(fdm_training_id, training_element) VALUES (1, 'Java OOD Intermediate and Advanced');
-- INSERT INTO training_content(fdm_training_id, training_element) VALUES (1, 'Java Data Access');
-- INSERT INTO training_content(fdm_training_id, training_element) VALUES (1, 'Spring Framework');
-- INSERT INTO training_content(fdm_training_id, training_element) VALUES (1, 'REST & Microservces');
-- INSERT INTO training_content(fdm_training_id, training_element) VALUES (1, 'React Framework');
-- INSERT INTO training_content(fdm_training_id, training_element) VALUES (1, 'Agile Project Management');
-- INSERT INTO training_content(fdm_training_id, training_element) VALUES (1, 'Group Project');
-- 
-- 
-- Skill Sets
-- INSERT INTO SKILL_SETS(skill_set_id, CV_id, name) VALUES (nextval('skillSet_id_seq'), 1, 'Programming languages');
-- 
-- INSERT INTO skills(skill_set_id, skill) VALUES (1, 'Java');
-- INSERT INTO skills(skill_set_id, skill) VALUES (1, 'Python');
-- INSERT INTO skills(skill_set_id, skill) VALUES (1, 'JavaScript');
-- INSERT INTO skills(skill_set_id, skill) VALUES (1, 'SQL');
-- INSERT INTO skills(skill_set_id, skill) VALUES (1, 'C++');
-- INSERT INTO skills(skill_set_id, skill) VALUES (1, 'MATLAB');


-- Education
INSERT INTO Education(education_id, CV_id, degree, study_title, university_name, university_place, start_date, end_date, thesis_title) VALUES (nextval('education_id_seq'), 1, 'B. Sc.', 'Mechatronics', 'HS Osnabrück', 'Osnabrück', '10/2011', '10/2015', 'Construction of a load handling device');

INSERT INTO key_modules(education_id, key_module) VALUES (1, 'automotive engineering');
INSERT INTO key_modules(education_id, key_module) VALUES (1, 'construction & CAD');
INSERT INTO key_modules(education_id, key_module) VALUES (1, 'business administration');
INSERT INTO key_modules(education_id, key_module) VALUES (1, 'embedded systems');
INSERT INTO key_modules(education_id, key_module) VALUES (1, 'mechanics of deformable bodies');
INSERT INTO key_modules(education_id, key_module) VALUES (1, 'digital technology');

-- Experience
INSERT INTO Experience(experience_id, CV_id, job_title, start_date, end_date, company_name, company_place) VALUES (nextval('experience_id_seq'), 1, 'Online customer manager', '11/2021', '08/2022', 'Sitel Group', 'Lisbon');

INSERT INTO position_features(experience_id, position_feature) VALUES (1, 'documentation and solving of customer´s inquiries');
INSERT INTO position_features(experience_id, position_feature) VALUES (1, 'coaching and supervision of new colleagues');

-- Certificate
INSERT INTO Certificates(CV_ID, certificate_id, certificate_name) VALUES (1,nextval('certificate_id_seq'), 'ITIL 4 foundation');
INSERT INTO Certificates(CV_ID, certificate_id, certificate_name) VALUES (1,nextval('certificate_id_seq'), 'ISTQB');
INSERT INTO Certificates(CV_ID, certificate_id, certificate_name) VALUES (1,nextval('certificate_id_seq'), 'Scrum (PSM1)');

-- Interest
INSERT INTO Interests(CV_ID, interest_id, interest_name) VALUES (1,nextval('interest_id_seq'), 'Programming');
INSERT INTO Interests(CV_ID, interest_id, interest_name) VALUES (1,nextval('interest_id_seq'), 'Drawing');

-- Hobby
INSERT INTO Hobbies(CV_ID, hobby_id, hobby_name) VALUES (1, nextval('hobby_id_seq'), 'Sports');
INSERT INTO Hobbies(CV_ID, hobby_id, hobby_name) VALUES (1, nextval('hobby_id_seq'), 'Computers');
INSERT INTO Hobbies(CV_ID, hobby_id, hobby_name) VALUES (1, nextval('hobby_id_seq'), 'Cars');

-- Competence
INSERT INTO Competences(CV_ID, competence_id, competence_name) VALUES (1,nextval('competence_id_seq'), 'Java');
INSERT INTO Competences(CV_ID, competence_id, competence_name) VALUES (1,nextval('competence_id_seq'), 'HTML / CSS / JavaScript');
INSERT INTO Competences(CV_ID, competence_id, competence_name) VALUES (1,nextval('competence_id_seq'), 'Spring Framework');
INSERT INTO Competences(CV_ID, competence_id, competence_name) VALUES (1,nextval('competence_id_seq'), 'JUnit');

-- Language
INSERT INTO Languages(CV_ID, language_id, language_type, language_level) VALUES (1,nextval('language_id_seq'), 'English', 'NATIVE');
INSERT INTO Languages(CV_ID, language_id, language_type, language_level) VALUES (1,nextval('language_id_seq'), 'German', 'ADVANCED');
INSERT INTO Languages(CV_ID, language_id, language_type, language_level) VALUES (1,nextval('language_id_seq'), 'Finnish', 'ADVANCED');
INSERT INTO Languages(CV_ID, language_id, language_type, language_level) VALUES (1,nextval('language_id_seq'), 'Spanish', 'ADVANCED');