package com.portfolio.controller;

import com.portfolio.model.Certification;
import com.portfolio.model.PortfolioData;
import com.portfolio.model.Project;
import com.portfolio.model.Skill;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PortfolioService {

    /**
     * Returns the complete portfolio data model.
     * To update your portfolio, just edit the values here — no HTML changes needed.
     */
    public PortfolioData getPortfolioData() {
        return PortfolioData.builder()
                .name("Pooja Dixit")
                .title("Java Spring Boot Developer")
                .tagline("Java Spring Boot Developer · 3+ Years @ TCS")
                .location("Gandhinagar, Gujarat")
                .email("pooja.dixit1920@gmail.com")
                .phone("+91-9054445949")
                .linkedinUrl("https://www.linkedin.com/in/pooja-dixit-3065691b7")
                .githubUrl("https://github.com/pxd27519")

                // Stats
                .yearsExperience("3+")

                // Skills
                .skills(buildSkills())

                // Projects
                .projects(buildProjects())

                // Certifications
                .certifications(buildCertifications())

                .build();
    }

    private List<Skill> buildSkills() {
        return List.of(
                Skill.builder().category("Backend")
                        .items(List.of("Java 17", "Spring Boot 3.x", "Spring Security", "Hibernate/JPA",
                                "REST APIs", "Resilience4j", "Spring MVC")).build(),

                Skill.builder().category("Messaging & Cache")
                        .items(List.of("Apache Kafka", "Redis", "@Cacheable", "@CacheEvict")).build(),

                Skill.builder().category("Databases")
                        .items(List.of("MySQL", "PostgreSQL", "Apache Cassandra", "SQL Query Optimization")).build(),

                Skill.builder().category("Data Processing")
                        .items(List.of("Python", "JSON", "ETL / Data Pipelines", "Data Validation", "Data Migration")).build(),

                Skill.builder().category("Cloud & DevOps")
                        .items(List.of("GCP (ACE Certified)", "AWS (Dev Certified)", "Docker", "Jenkins",
                                "GitHub Actions", "CI/CD")).build(),

                Skill.builder().category("Patterns")
                        .items(List.of("Microservices Architecture", "RBAC", "Event-Driven Architecture")).build(),

                Skill.builder().category("Testing & Docs")
                        .items(List.of("JUnit 5", "Mockito", "MockMvc")).build(),

                Skill.builder().category("Tools")
                        .items(List.of("Git", "Maven", "IntelliJ IDEA", "Postman", "JIRA", "VS Code")).build()
        );
    }

    private List<Project> buildProjects() {
        return List.of(
                Project.builder()
                        .number("01")
                        .title("Employee Management System")
                        .description("Full-stack RBAC system with Admin, Manager and Employee roles built on Spring Boot 3.2 and MySQL. "
                                + "Endpoints secured with Spring Security and JWT, APIs documented with Swagger/OpenAPI 3, "
                                + "Angular 17 frontend with route guards and JWT interceptors, and CI/CD via GitHub Actions.")
                        .techStack(List.of("Java 17", "Spring Boot 3.2", "Spring Security", "JWT",
                                "Angular 17", "MySQL", "Swagger", "GitHub Actions"))
                        .githubUrl("https://github.com/pooja-dixit/employee-management-system")
                        .build(),

                Project.builder()
                        .number("02")
                        .title("Data Maintenance System")
                        .description("Modular microservices architecture for enterprise data management "
                                + "— each service independently deployable via Docker containers "
                                + "orchestrated on Kubernetes. Circuit breaker patterns for fault "
                                + "tolerance. Automated Postman & Bruno test suites integrated into CI pipeline.")
                        .techStack(List.of("Java", "Spring Boot", "PostgreSQL",
                                "Docker", "Kubernetes", "Angular", "Postman"))
                        .githubUrl("https://github.com/pooja-dixit/data-maintenance-system")
                        .build(),

                Project.builder()
                        .number("03")
                        .title("Portfolio Website")
                        .description("Personal developer portfolio built as a Spring Boot + Thymeleaf MVC application, containerized "
                                + "with Docker and deployed on Render with Spring Actuator health monitoring. "
                                + "Full test coverage using JUnit 5, Mockito and MockMvc.")
                        .techStack(List.of("Java 17", "Spring Boot 3.2", "Thymeleaf", "Docker",
                                "Maven", "Spring Actuator"))
                        .githubUrl("https://github.com/pxd27519/portfolio")
                        .build()
        );
    }

    private List<Certification> buildCertifications() {
        return List.of(
                Certification.builder()
                        .icon("☁️")
                        .name("Associate Cloud Engineer")
                        .issuer("Google Cloud Platform")
                        .credentialId("GCP-ACE-VERIFIED")
                        .build(),

                Certification.builder()
                        .icon("⚡")
                        .name("Developer — Associate")
                        .issuer("Amazon Web Services")
                        .credentialId("AWS-DEV-VERIFIED")
                        .build(),

                Certification.builder()
                        .icon("🎓")
                        .name("B.E. Electronics & Communication Engg.")
                        .issuer("Gujarat Technological University · 2023")
                        .credentialId("GEC Bharuch")
                        .build()
        );
    }
}