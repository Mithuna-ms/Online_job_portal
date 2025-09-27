CREATE DATABASE job_portal;

USE job_portal;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

CREATE TABLE jobs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    company VARCHAR(100) NOT NULL,
    location VARCHAR(100) NOT NULL,
    description TEXT
);

-- Insert sample jobs
INSERT INTO jobs(title, company, location, description) VALUES
('Software Engineer', 'ABC Tech', 'Bangalore', 'Java, Spring Boot, SQL'),
('Frontend Developer', 'XYZ Web', 'Remote', 'HTML, CSS, React'),
('Data Analyst', 'DataCorp', 'Hyderabad', 'Python, SQL, PowerBI');
-- Insert additional sample jobs
INSERT INTO jobs(title, company, location, description) VALUES
('Software Engineer', 'ABC Tech', 'Bangalore', 'Java, Spring Boot, SQL'),
('Frontend Developer', 'XYZ Web', 'Remote', 'HTML, CSS, React'),
('Data Analyst', 'DataCorp', 'Hyderabad', 'Python, SQL, PowerBI'),
('Product Manager', 'Innovatech', 'Chennai', 'Agile, Roadmap Planning, Stakeholder Management'),
('UX/UI Designer', 'Designify', 'Bangalore', 'Figma, User Research, Prototyping'),
('Marketing Specialist', 'MarketMinds', 'Delhi', 'SEO, Content Strategy, Analytics'),
('Sales Executive', 'SalesForce', 'Mumbai', 'Lead Generation, CRM, Negotiation'),
('HR Manager', 'PeopleFirst', 'Pune', 'Recruitment, Employee Relations, HR Policies'),
('Business Analyst', 'BizConsult', 'Kolkata', 'Data Analysis, Reporting, Stakeholder Communication'),
('Full Stack Developer', 'TechSolutions', 'Remote', 'Node.js, React, MongoDB'),
('DevOps Engineer', 'CloudOps', 'Hyderabad', 'AWS, Docker, CI/CD'),
('Quality Assurance Engineer', 'Testify', 'Chennai', 'Manual Testing, Automation, Bug Tracking'),
('Database Administrator', 'DataGuard', 'Bangalore', 'MySQL, Performance Tuning, Backup Strategies'),
('Network Engineer', 'NetConnect', 'Delhi', 'Cisco, Routing, Network Security'),
('System Administrator', 'SysAdmin Co.', 'Mumbai', 'Linux, Virtualization, Cloud Infrastructure');
ALTER TABLE jobs ADD posted_by INT;
select * from users;
select * from jobs;
select * from applications;
