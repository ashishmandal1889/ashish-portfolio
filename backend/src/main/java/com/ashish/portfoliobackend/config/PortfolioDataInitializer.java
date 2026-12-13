package com.ashish.portfoliobackend.config;

import com.ashish.portfoliobackend.dto.*;
import com.ashish.portfoliobackend.entity.CredentialType;
import com.ashish.portfoliobackend.service.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

@Configuration
public class PortfolioDataInitializer {

    @Bean
    CommandLineRunner initPortfolioData(
            AboutService aboutService,
            ContactService contactService,
            CredentialService credentialService,
            EducationService educationService,
            ExperienceService experienceService,
            ProjectService projectService,
            SkillService skillService
    ) {
        return args -> {
            // 1. Initialize About if empty
            if (aboutService.getAll().isEmpty()) {
                aboutService.create(new AboutDto(
                        null,
                        "About Me",
                        "I am a Computer Science Engineering undergraduate interested in software engineering, full-stack development, and Artificial Intelligence. I enjoy building practical applications and learning technologies that solve real-world problems."
                ));
            }

            // 2. Initialize Contact if empty
            if (contactService.getAll().isEmpty()) {
                ContactDto contact = new ContactDto();
                contact.setEmail("ashishmandal1889@gmail.com");
                contact.setPhone("+91-9113458404");
                contact.setLocation("Bengaluru, Karnataka, India");
                contact.setGithub("https://github.com/ashishmandal1889");
                contact.setLinkedIn("https://www.linkedin.com/in/ashish-kumar-a802192a0/");
                contact.setLeetCode("https://leetcode.com/u/ashishmandal1889/");
                contactService.create(contact);
            }

            // 3. Initialize Education if empty
            if (educationService.getAll().isEmpty()) {
                educationService.create(new EducationDto(
                        null,
                        "SEA College of Engineering & Technology",
                        "Bachelor of Engineering – Computer Science and Engineering",
                        "Computer Science and Engineering",
                        "CGPA: 7.8/10 | Visvesvaraya Technological University (VTU)",
                        LocalDate.of(2023, 1, 1),
                        LocalDate.of(2027, 1, 1),
                        true
                ));
            }

            // 4. Initialize Projects if empty
            if (projectService.getAll().isEmpty()) {
                List<ProjectDto> defaultProjects = List.of(
                        new ProjectDto(
                                null,
                                "SentinelSOS",
                                "A safety application concept with emergency SOS, location tracking, voice-based alerts, and ML-based area risk estimation.",
                                "Python, FastAPI, PostgreSQL, Scikit-learn, React",
                                "https://github.com/ashishmandal1889/Sentinel_SOS",
                                null,
                                "AI-Powered Women Safety System",
                                "AI & Safety System",
                                "2026",
                                null,
                                "In Development",
                                null
                        ),
                        new ProjectDto(
                                null,
                                "MindFlow AI",
                                "An application designed to support personal reflection and growth using AI-powered features with Gemini API.",
                                "Node.js, Express.js, Firebase Auth, Firestore, Gemini API, Docker",
                                "https://github.com/ashishmandal1889/mindflow-ai",
                                "https://mindflow-ai-9fho.onrender.com",
                                "AI-Powered Reflection & Personal Growth Platform",
                                "Full-Stack AI Application",
                                "2026",
                                null,
                                "Deployed",
                                null
                        ),
                        new ProjectDto(
                                null,
                                "Wanderlust",
                                "An Airbnb-style application for exploring and managing property listings with reviews and secure auth.",
                                "JavaScript, Node.js, Express.js, MongoDB",
                                "https://github.com/ashishmandal1889/wanderlust",
                                "https://wanderlust-1-ph3e.onrender.com/",
                                "Full-Stack Travel & Property Listing Application",
                                "Web Application",
                                "2025",
                                null,
                                "Deployed",
                                null
                        ),
                        new ProjectDto(
                                null,
                                "Narrivox AI",
                                "An AI application that helps generate structured, topic-relevant YouTube video scripts via generative AI.",
                                "JavaScript, AI Integration, Web Development",
                                "https://github.com/ashishmandal1889/narrivox-ai",
                                "https://narrivox-ai.vercel.app/",
                                "AI-Powered YouTube Script Generator",
                                "AI Content Platform",
                                "2026",
                                null,
                                "Deployed",
                                null
                        ),
                        new ProjectDto(
                                null,
                                "AWS Cloud Infrastructure & Monitoring Automation",
                                "Configured high-availability AWS infrastructure, EC2, VPC, S3, IAM, CloudWatch monitoring, SNS alerting, automated log archiving, and backups.",
                                "AWS, EC2, VPC, S3, IAM, CloudWatch, SNS, Linux, Python, Bash",
                                "https://github.com/ashishmandal1889/aws-cloud-infrastructure-project",
                                "http://ashish-aws-project.duckdns.org/",
                                "Cloud Infrastructure & Systems Deployment",
                                "Cloud & DevOps",
                                "2026",
                                null,
                                "Operational",
                                null
                        ),
                        new ProjectDto(
                                null,
                                "Amaanitvam Foundation",
                                "Contributing to the official monorepo digital ecosystem for Amaanitvam Foundation, powering the public NGO website, administrative portal, team dashboard, learning management system, and modular backend APIs.",
                                "React, Vite, Node.js, Express.js, MongoDB, Firebase Auth, REST APIs",
                                "https://github.com/ashishmandal1889/amaanitvam-foundation",
                                "https://www.amaanitvam.org/",
                                "Creating Opportunities, Building Stronger Communities",
                                "Organization Contribution",
                                "2026",
                                "Full-Stack Developer Intern",
                                "Intern · Live",
                                "Live Site"
                        ),
                        new ProjectDto(
                                null,
                                "Annara – Food Rescue Network",
                                "Developed the backend REST APIs with Java, Spring Boot, and Spring MVC, configured MongoDB Atlas connectivity and environment settings, verified endpoints with Postman, and containerized and deployed the application with Docker on Render.",
                                "Java, Spring Boot, Spring MVC, REST APIs, MongoDB, MongoDB Atlas, Docker, Render, Postman",
                                "https://github.com/ashishmandal1889/Annara-Food-Rescue-Network",
                                "https://annara-food-rescue-network.onrender.com/",
                                "Food Rescue & Surplus Donation Management Platform",
                                "Backend & Deployment",
                                "2026",
                                "Backend Development & Deployment",
                                "Deployed",
                                null
                        )
                );

                for (ProjectDto defProj : defaultProjects) {
                    projectService.create(defProj);
                }
            }

            // 5. Initialize Experiences if empty
            if (experienceService.getAll().isEmpty()) {
                List<ExperienceDto> defaultExperiences = List.of(
                        new ExperienceDto(
                                null,
                                "Amaanitvam Foundation",
                                "Full-Stack Developer Intern",
                                "Contributing to the official monorepo digital ecosystem powering the public NGO website, administrative portal, team dashboard, learning management system, and modular backend APIs.\nCollaborating on React and Vite frontend applications across the monorepo workspace.\nWorking with Node.js, Express.js, MongoDB, and Firebase Authentication role-based access workflows.\nContributing features, fixes, and enhancements through GitHub pull requests in a remote team environment.",
                                LocalDate.of(2026, 11, 1),
                                null,
                                true,
                                "Remote",
                                "React, Vite, Node.js, Express.js, MongoDB, Firebase Auth, Git"
                        ),
                        new ExperienceDto(
                                null,
                                "Thiranex",
                                "Full Stack Development Intern",
                                "Developed full-stack web applications, integrating responsive interfaces with backend services and RESTful APIs.\nWorked on full-stack development tasks and client-facing interfaces.\nDeveloped personal portfolio website and modular application components.\nCollaborated on frontend engineering, backend integrations, and version control workflows.",
                                LocalDate.of(2026, 10, 1),
                                LocalDate.of(2026, 11, 30),
                                false,
                                "Bengaluru, India",
                                "React, JavaScript, REST APIs, CSS3, Git"
                        ),
                        new ExperienceDto(
                                null,
                                "Code Unnati – SAP & Edunet Foundation",
                                "Machine Learning Engineer Trainee",
                                "Undertaking Machine Learning Engineer training through the Code Unnati programme by SAP and Edunet Foundation, focusing on Python, Machine Learning, and practical data analysis.\nDeveloping foundational and applied knowledge of Python programming for data science.\nLearning core Machine Learning and Artificial Intelligence concepts and model workflows.\nExploring data analysis techniques and hands-on practical implementation activities.",
                                LocalDate.of(2026, 8, 10),
                                null,
                                true,
                                "Bengaluru, India",
                                "Python, Machine Learning, Artificial Intelligence, Data Analysis"
                        ),
                        new ExperienceDto(
                                null,
                                "AWS Cloud Infrastructure & Monitoring Automation",
                                "Cloud Infrastructure Architect",
                                "Configured secure and resilient cloud infrastructure on AWS, establishing automated monitoring, alerts, and log archiving.\nConfigured AWS VPC, EC2 instance environments, and S3 secure storage buckets.\nImplemented continuous system monitoring and automated alerts using CloudWatch and SNS.\nAutomated log archiving and backup routines using Bash, cron schedules, and Python scripts.",
                                LocalDate.of(2026, 2, 1),
                                LocalDate.of(2026, 3, 31),
                                false,
                                "Bengaluru, India",
                                "AWS, EC2, VPC, S3, CloudWatch, SNS, Linux, Python, Bash"
                        )
                );

                for (ExperienceDto defExp : defaultExperiences) {
                    experienceService.create(defExp);
                }
            }

            // 6. Initialize Skills non-destructively
            skillService.initDefaultSkills();

            // 7. Initialize Credentials if empty
            if (credentialService.getAll().isEmpty()) {
                List<CredentialDto> defaultCredentials = List.of(
                        new CredentialDto(null, "Artificial Intelligence Fundamentals", CredentialType.CERTIFICATE, "IBM SkillsBuild", null, LocalDate.of(2024, 9, 4), null),
                        new CredentialDto(null, "Building RAG Apps Using MongoDB", CredentialType.CERTIFICATE, "MongoDB", null, LocalDate.of(2026, 10, 22), null),
                        new CredentialDto(null, "Data Analytics Essentials", CredentialType.CERTIFICATE, "Coursera", null, LocalDate.of(2023, 7, 28), null),
                        new CredentialDto(null, "Observability for AI Agents", CredentialType.CERTIFICATE, "MongoDB", null, LocalDate.of(2026, 10, 22), null),
                        new CredentialDto(null, "Code Unnati Program", CredentialType.CERTIFICATE, "SAP and Edunet Foundation", "Machine Learning training and exposure to emerging technologies.", null, null),
                        new CredentialDto(null, "100+ Data Structures & Algorithms Solved", CredentialType.ACHIEVEMENT, "LeetCode", "Consistent problem-solving in algorithms and data structures.", null, "https://leetcode.com/u/ashishmandal1889/"),
                        new CredentialDto(null, "Hackathon Competitions & AI Innovation", CredentialType.ACHIEVEMENT, "Aptos Ctrl+Move, KRNL Dekoded & Hack2Skill", "Built MindFlow AI during Hack2Skill; explored AI and Web3 architectures.", null, null),
                        new CredentialDto(null, "AI-Enabled Online Food Management System for Reducing Food Waste", CredentialType.PUBLICATION, "International Journal of Innovative Research in Technology (IJIRT)", "Volume 13, Issue 7, Dec 2026 (pp. 2159–2164) · DOI: 10.64643/IJIRT212312", LocalDate.of(2026, 12, 1), "https://doi.org/10.64643/IJIRT212312"),
                        new CredentialDto(null, "Smart Waste Monitoring System for Sustainable Smart Cities", CredentialType.PUBLICATION, "International Journal Research Publication Analysis (IJRPA)", "Volume 2, Issue 1, Jan 2026 · DOI: 101555/ijrpa.5184", LocalDate.of(2026, 1, 1), null)
                );

                for (CredentialDto defCred : defaultCredentials) {
                    credentialService.create(defCred);
                }
            }
        };
    }
}
