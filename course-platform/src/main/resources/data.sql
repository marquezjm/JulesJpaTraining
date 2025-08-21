-- Delete existing data to ensure a clean slate on restart
DELETE FROM user_courses;
DELETE FROM topic_progress;
DELETE FROM downloadables;
DELETE FROM topics;
DELETE FROM modules;
DELETE FROM courses;
DELETE FROM users;

-- Insert Courses
INSERT INTO courses (id, name, description) VALUES (1, 'Spring Boot Basics', 'An introduction to the Spring Boot framework.');
INSERT INTO courses (id, name, description) VALUES (2, 'Mastering JPA and Hibernate', 'A deep dive into Java Persistence API and Hibernate.');

-- Insert Modules for Course 1
INSERT INTO modules (id, name, course_id) VALUES (1, 'Module 1: Getting Started', 1);
INSERT INTO modules (id, name, course_id) VALUES (2, 'Module 2: Core Concepts', 1);

-- Insert Topics for Module 1
INSERT INTO topics (id, name, content_url, module_id) VALUES (1, 'Introduction to Spring Boot', 'https://www.youtube.com/watch?v=videoseries', 1);
INSERT INTO topics (id, name, content_url, module_id) VALUES (2, 'Setting up your Environment', 'https://www.youtube.com/watch?v=videoseries', 1);

-- Insert Topics for Module 2
INSERT INTO topics (id, name, content_url, module_id) VALUES (3, 'Beans and Dependency Injection', 'https://www.youtube.com/watch?v=videoseries', 2);

-- Insert Downloadables for Topic 1
INSERT INTO downloadables (id, name, url, topic_id) VALUES (1, 'Presentation Slides', 'https://example.com/slides1.pdf', 1);
INSERT INTO downloadables (id, name, url, topic_id) VALUES (2, 'Source Code', 'https://example.com/code1.zip', 1);

-- Insert Modules for Course 2
INSERT INTO modules (id, name, course_id) VALUES (3, 'Module 1: JPA Fundamentals', 2);

-- Insert Topics for Module 3
INSERT INTO topics (id, name, content_url, module_id) VALUES (4, 'Entities and Relationships', 'https://www.youtube.com/watch?v=videoseries', 3);

-- Insert a test user with a known password ('password')
INSERT INTO users (id, username, password, roles) VALUES (1, 'testuser', '$2a$10$8sUppG5g3A9gAPEK3TfI7.x.PLd22cFAJdD0jJb4Qmr3dI9wG/tG.', 'ROLE_USER');

-- Pre-enroll the test user in a course
INSERT INTO user_courses(user_id, course_id) VALUES (1, 1);

-- Pre-complete a topic for the test user
INSERT INTO topic_progress(user_id, topic_id, completed_at) VALUES(1, 1, CURRENT_TIMESTAMP);
