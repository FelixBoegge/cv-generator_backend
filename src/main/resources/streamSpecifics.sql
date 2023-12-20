-- stream specifics
INSERT INTO Stream_Specifics(stream_specifics_id, stream) VALUES (nextval('stream_specifics_id_seq'), 'technical');
INSERT INTO Stream_Specifics(stream_specifics_id, stream) VALUES (nextval('stream_specifics_id_seq'), 'business');

-- pre-set competences
INSERT INTO stream_specific_competences(stream_specifics_id, stream_specific_competence) VALUES (1, 'Java');
INSERT INTO stream_specific_competences(stream_specifics_id, stream_specific_competence) VALUES (1, 'HTML/CSS/JavaScript');
INSERT INTO stream_specific_competences(stream_specifics_id, stream_specific_competence) VALUES (1, 'Junit');
INSERT INTO stream_specific_competences(stream_specifics_id, stream_specific_competence) VALUES (1, 'Eclipse');
INSERT INTO stream_specific_competences(stream_specifics_id, stream_specific_competence) VALUES (1, 'Maven');
INSERT INTO stream_specific_competences(stream_specifics_id, stream_specific_competence) VALUES (1, 'Git');
INSERT INTO stream_specific_competences(stream_specifics_id, stream_specific_competence) VALUES (1, 'MySQL');
INSERT INTO stream_specific_competences(stream_specifics_id, stream_specific_competence) VALUES (1, 'UML');

INSERT INTO stream_specific_competences(stream_specifics_id, stream_specific_competence) VALUES (2, 'MySQL');
INSERT INTO stream_specific_competences(stream_specifics_id, stream_specific_competence) VALUES (2, 'BPMN');
INSERT INTO stream_specific_competences(stream_specifics_id, stream_specific_competence) VALUES (2, 'UML');


-- FDM training content
INSERT INTO training_content(stream_specifics_id, training_element) VALUES (1, 'Professional Skills');
INSERT INTO training_content(stream_specifics_id, training_element) VALUES (1, 'SQL');
INSERT INTO training_content(stream_specifics_id, training_element) VALUES (1, 'Unix');
INSERT INTO training_content(stream_specifics_id, training_element) VALUES (1, 'Java Fundamentals');
INSERT INTO training_content(stream_specifics_id, training_element) VALUES (1, 'Java OOD Intermediate and Advanced');
INSERT INTO training_content(stream_specifics_id, training_element) VALUES (1, 'Java Data Access');
INSERT INTO training_content(stream_specifics_id, training_element) VALUES (1, 'Spring Framework');
INSERT INTO training_content(stream_specifics_id, training_element) VALUES (1, 'Rest & Microservices');
INSERT INTO training_content(stream_specifics_id, training_element) VALUES (1, 'React Framework');
INSERT INTO training_content(stream_specifics_id, training_element) VALUES (1, 'Agile Project Management');
INSERT INTO training_content(stream_specifics_id, training_element) VALUES (1, 'Group Project');

INSERT INTO training_content(stream_specifics_id, training_element) VALUES (2, 'Professinal Skills');
INSERT INTO training_content(stream_specifics_id, training_element) VALUES (2, 'SQL');
INSERT INTO training_content(stream_specifics_id, training_element) VALUES (2, 'Excel VBA');
INSERT INTO training_content(stream_specifics_id, training_element) VALUES (2, 'Project Management Office');
INSERT INTO training_content(stream_specifics_id, training_element) VALUES (2, 'Requirements Engineering, Workshops and Business Process Modelling');
INSERT INTO training_content(stream_specifics_id, training_element) VALUES (2, 'System Modelling Techniques, Testing, Benefits Realisation and Change Management');
INSERT INTO training_content(stream_specifics_id, training_element) VALUES (2, 'Final Project');
INSERT INTO training_content(stream_specifics_id, training_element) VALUES (2, 'Business Analysis Certification Preparation');