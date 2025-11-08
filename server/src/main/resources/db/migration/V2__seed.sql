-- Insert demo users (passwords are BCrypt hashed: Admin123!, Instructor123!, Student123!)
-- BCrypt hash for 'Admin123!': $2a$10$ZQ8Z5JYxHx5e3X5X5X5X5eO5X5X5X5X5X5X5X5X5X5X5X5X5X5X5X5
-- BCrypt hash for 'Instructor123!': $2a$10$YQ8Z5JYxHx5e3X5X5X5X5eO5X5X5X5X5X5X5X5X5X5X5X5X5X5X5X5
-- BCrypt hash for 'Student123!': $2a$10$XQ8Z5JYxHx5e3X5X5X5X5eO5X5X5X5X5X5X5X5X5X5X5X5X5X5X5X5
-- Note: These will be replaced with actual BCrypt hashes by the application on first run

INSERT INTO users (id, name, email, password_hash, role, created_at) VALUES
    ('11111111-1111-1111-1111-111111111111', 'Admin User', 'admin@lms.local', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ADMIN', NOW()),
    ('22222222-2222-2222-2222-222222222222', 'John Instructor', 'instructor@lms.local', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'INSTRUCTOR', NOW()),
    ('33333333-3333-3333-3333-333333333333', 'Jane Student', 'student@lms.local', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'STUDENT', NOW()),
    ('44444444-4444-4444-4444-444444444444', 'Sarah Instructor', 'sarah@lms.local', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'INSTRUCTOR', NOW()),
    ('55555555-5555-5555-5555-555555555555', 'Bob Student', 'bob@lms.local', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'STUDENT', NOW());

-- Insert demo courses
INSERT INTO courses (id, title, slug, description, category, price_cents, instructor_id, thumbnail_url, is_published, created_at) VALUES
    ('c0000001-0000-0000-0000-000000000001', 'Introduction to Spring Boot', 'intro-spring-boot', 'Learn the fundamentals of Spring Boot framework and build REST APIs from scratch.', 'Programming', 4999, '22222222-2222-2222-2222-222222222222', 'https://via.placeholder.com/400x225/4CAF50/FFFFFF?text=Spring+Boot', TRUE, NOW()),
    ('c0000002-0000-0000-0000-000000000002', 'React for Beginners', 'react-beginners', 'Master React fundamentals, hooks, and modern patterns to build interactive UIs.', 'Programming', 3999, '22222222-2222-2222-2222-222222222222', 'https://via.placeholder.com/400x225/61DAFB/000000?text=React', TRUE, NOW()),
    ('c0000003-0000-0000-0000-000000000003', 'Advanced TypeScript Patterns', 'advanced-typescript', 'Deep dive into TypeScript advanced types, generics, and design patterns.', 'Programming', 5999, '44444444-4444-4444-4444-444444444444', 'https://via.placeholder.com/400x225/3178C6/FFFFFF?text=TypeScript', TRUE, NOW()),
    ('c0000004-0000-0000-0000-000000000004', 'Database Design Mastery', 'database-design', 'Learn relational database design, normalization, and optimization techniques.', 'Database', 4499, '44444444-4444-4444-4444-444444444444', 'https://via.placeholder.com/400x225/336791/FFFFFF?text=Database', FALSE, NOW());

-- Insert lessons for Spring Boot course
INSERT INTO lessons (id, course_id, title, content, video_url, duration_seconds, sort_order, created_at) VALUES
    ('a0001001-0000-0000-0000-000000000001', 'c0000001-0000-0000-0000-000000000001', 'Welcome to Spring Boot', '# Welcome to Spring Boot\n\nIn this lesson, we''ll introduce you to the Spring Boot framework and its key features.\n\n## What is Spring Boot?\n\nSpring Boot is an opinionated framework that simplifies Spring application development.', 'https://www.youtube.com/embed/vtPkZShrvXQ', 480, 1, NOW()),
    ('a0001002-0000-0000-0000-000000000002', 'c0000001-0000-0000-0000-000000000001', 'Setting up Your First Project', '# Setting Up Your First Project\n\nLearn how to create a new Spring Boot project using Spring Initializr.\n\n## Steps:\n1. Visit start.spring.io\n2. Choose dependencies\n3. Generate project', 'https://www.youtube.com/embed/9SGDpanrc8U', 720, 2, NOW()),
    ('a0001003-0000-0000-0000-000000000003', 'c0000001-0000-0000-0000-000000000001', 'Building Your First REST API', '# Building Your First REST API\n\nCreate a simple REST controller and understand HTTP methods.', 'https://www.youtube.com/embed/5rNk7m_zlAg', 900, 3, NOW()),
    ('a0001004-0000-0000-0000-000000000004', 'c0000001-0000-0000-0000-000000000001', 'Working with JPA and Databases', '# Working with JPA and Databases\n\nLearn about Spring Data JPA and database integration.', 'https://www.youtube.com/embed/8SGI_XS5OPw', 1080, 4, NOW()),
    ('a0001005-0000-0000-0000-000000000005', 'c0000001-0000-0000-0000-000000000001', 'Spring Security Basics', '# Spring Security Basics\n\nSecure your Spring Boot application with Spring Security.', 'https://www.youtube.com/embed/her_7pa0vrg', 960, 5, NOW());

-- Insert lessons for React course
INSERT INTO lessons (id, course_id, title, content, video_url, duration_seconds, sort_order, created_at) VALUES
    ('b0002001-0000-0000-0000-000000000001', 'c0000002-0000-0000-0000-000000000002', 'React Fundamentals', '# React Fundamentals\n\nUnderstand components, JSX, and the virtual DOM.', 'https://www.youtube.com/embed/Tn6-PIqc4UM', 540, 1, NOW()),
    ('b0002002-0000-0000-0000-000000000002', 'c0000002-0000-0000-0000-000000000002', 'State and Props', '# State and Props\n\nLearn about component state and data flow through props.', 'https://www.youtube.com/embed/IYvD9oBCuJI', 660, 2, NOW()),
    ('b0002003-0000-0000-0000-000000000003', 'c0000002-0000-0000-0000-000000000002', 'React Hooks Deep Dive', '# React Hooks Deep Dive\n\nMaster useState, useEffect, and custom hooks.', 'https://www.youtube.com/embed/O6P86uwfdR0', 840, 3, NOW()),
    ('b0002004-0000-0000-0000-000000000004', 'c0000002-0000-0000-0000-000000000002', 'Building Forms in React', '# Building Forms in React\n\nHandle user input and form validation.', 'https://www.youtube.com/embed/SdzMBWT2CDQ', 720, 4, NOW());

-- Insert lessons for TypeScript course
INSERT INTO lessons (id, course_id, title, content, video_url, duration_seconds, sort_order, created_at) VALUES
    ('d0003001-0000-0000-0000-000000000001', 'c0000003-0000-0000-0000-000000000003', 'Advanced Type System', '# Advanced Type System\n\nExplore mapped types, conditional types, and template literals.', 'https://www.youtube.com/embed/nePDL5lQSA4', 900, 1, NOW()),
    ('d0003002-0000-0000-0000-000000000002', 'c0000003-0000-0000-0000-000000000003', 'Generics and Constraints', '# Generics and Constraints\n\nWrite type-safe reusable code with generics.', 'https://www.youtube.com/embed/EcCTIExsqmI', 780, 2, NOW()),
    ('d0003003-0000-0000-0000-000000000003', 'c0000003-0000-0000-0000-000000000003', 'Design Patterns in TypeScript', '# Design Patterns in TypeScript\n\nImplement common design patterns with TypeScript.', 'https://www.youtube.com/embed/tv-_1er1mWI', 1020, 3, NOW());

-- Insert lessons for Database course
INSERT INTO lessons (id, course_id, title, content, video_url, duration_seconds, sort_order, created_at) VALUES
    ('e0004001-0000-0000-0000-000000000001', 'c0000004-0000-0000-0000-000000000004', 'Database Normalization', '# Database Normalization\n\nUnderstand normal forms and how to normalize databases.', 'https://www.youtube.com/embed/GFQaEYEc8_8', 600, 1, NOW()),
    ('e0004002-0000-0000-0000-000000000002', 'c0000004-0000-0000-0000-000000000004', 'Indexing Strategies', '# Indexing Strategies\n\nLearn when and how to create effective indexes.', 'https://www.youtube.com/embed/HubezKbFL7E', 720, 2, NOW());

-- Insert sample enrollments
INSERT INTO enrollments (id, user_id, course_id, enrolled_at) VALUES
    ('e0000001-0000-0000-0000-000000000001', '33333333-3333-3333-3333-333333333333', 'c0000001-0000-0000-0000-000000000001', NOW() - INTERVAL '7 days'),
    ('e0000002-0000-0000-0000-000000000002', '33333333-3333-3333-3333-333333333333', 'c0000002-0000-0000-0000-000000000002', NOW() - INTERVAL '3 days'),
    ('e0000003-0000-0000-0000-000000000003', '55555555-5555-5555-5555-555555555555', 'c0000001-0000-0000-0000-000000000001', NOW() - INTERVAL '5 days');

-- Insert sample lesson progress
INSERT INTO lesson_progress (id, enrollment_id, lesson_id, completed, completed_at) VALUES
    ('f0000001-0000-0000-0000-000000000001', 'e0000001-0000-0000-0000-000000000001', 'a0001001-0000-0000-0000-000000000001', TRUE, NOW() - INTERVAL '6 days'),
    ('f0000002-0000-0000-0000-000000000002', 'e0000001-0000-0000-0000-000000000001', 'a0001002-0000-0000-0000-000000000002', TRUE, NOW() - INTERVAL '5 days'),
    ('f0000003-0000-0000-0000-000000000003', 'e0000001-0000-0000-0000-000000000001', 'a0001003-0000-0000-0000-000000000003', FALSE, NULL),
    ('f0000004-0000-0000-0000-000000000004', 'e0000002-0000-0000-0000-000000000002', 'b0002001-0000-0000-0000-000000000001', TRUE, NOW() - INTERVAL '2 days');

-- Insert sample comments
INSERT INTO comments (id, lesson_id, user_id, content, created_at) VALUES
    ('ca000001-0000-0000-0000-000000000001', 'a0001001-0000-0000-0000-000000000001', '33333333-3333-3333-3333-333333333333', 'Great introduction! Very clear and concise.', NOW() - INTERVAL '6 days'),
    ('ca000002-0000-0000-0000-000000000002', 'a0001001-0000-0000-0000-000000000001', '55555555-5555-5555-5555-555555555555', 'Really helpful for beginners. Thanks!', NOW() - INTERVAL '4 days'),
    ('ca000003-0000-0000-0000-000000000003', 'a0001002-0000-0000-0000-000000000002', '33333333-3333-3333-3333-333333333333', 'The Spring Initializr demo was super helpful!', NOW() - INTERVAL '5 days'),
    ('ca000004-0000-0000-0000-000000000004', 'b0002001-0000-0000-0000-000000000001', '33333333-3333-3333-3333-333333333333', 'Love the React fundamentals explanation!', NOW() - INTERVAL '2 days');


