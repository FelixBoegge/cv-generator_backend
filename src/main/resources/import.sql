-- FDM Training
INSERT INTO FDM_TRAINING(FDM_Training_ID, CV_ID, Name, Start_Month, End_Month, Training_Content)
VALUES (nextval('FDM_Training_ID'), 1, 'Java Development', '01.05.2023', '29.0.7.2023',
['Professional Skills', 'SQL', 'UNIX', 'Java Fundamentals', 'Java OOD Intermediate and Advanced','Java Data Access', 
'Spring Framework', 'REST & Microservces', 'React Framework', 'Agile Project Management', 'Group Project']);


-- Skill Sets
INSERT INTO SKILL_SETS(Skill_Set_ID, CV_ID, Name, Skills)
VALUES (nextval('Skill_Set_ID'), 1, 'Programming languages', ['Java', 'Python', 'JavaScript', 'SQL', 'C++', 'MATLAB']);


-- Education
INSERT INTO Education((education_id, CV_ID, degree, university_name, start_date, end_date, degree_thesis, main_courses)
VALUES (nextval(education_id), 1, 'B. Sc. Mechatronics', 'HS Osnabrück', '01.10.2011', '03.10.2015', 'Construction of a load handling device', 
['automotive engineering', 'construction & CAD', 'business administration', 'embedded systems', 'mechanics of deformable bodies', 'digital technology']);


-- Experience
INSERT INTO Experience(experience_id, CV_ID, position, start_date, end_date, description, company_name, position_features)
VALUES (nextval(experience_id), 1, 'Online customer manager', '01.11.2021', '30.08.2022', 
'Care for responsibility for international Porsche customers and their inquiries', 'Sitel Group', 
['documentation and solving of customer´s inquiries', 'coaching and supervision of new colleagues']);


--CV Template
INSERT INTO CV_Template(CV_ID, First_Name, Last_Name, Stream, Profile, Hobby)
VALUES (nextval(CV_ID), 'Felix', 'Bögge', 'TECHNICAL', 'That is me and my profile text.', 'Felix likes to play American Football, riding the bike and cooking');