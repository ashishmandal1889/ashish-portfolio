package com.ashish.portfoliobackend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 2000)
    private String description;

    @Column(nullable = false)
    private String technologies;

    private String githubUrl;

    private String liveUrl;

    private String tagline;

    private String category;

    @Column(name = "project_year")
    private String year;

    private String contribution;

    private String status;

    private String liveLabel;

    public Project() {
    }

    public Project(
            String title,
            String description,
            String technologies,
            String githubUrl,
            String liveUrl
    ) {
        this(title, description, technologies, githubUrl, liveUrl, null, null, null, null, null, null);
    }

    public Project(
            String title,
            String description,
            String technologies,
            String githubUrl,
            String liveUrl,
            String tagline,
            String category,
            String year,
            String contribution,
            String status,
            String liveLabel
    ) {
        this.title = title;
        this.description = description;
        this.technologies = technologies;
        this.githubUrl = githubUrl;
        this.liveUrl = liveUrl;
        this.tagline = tagline;
        this.category = category;
        this.year = year;
        this.contribution = contribution;
        this.status = status;
        this.liveLabel = liveLabel;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getTechnologies() {
        return technologies;
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public String getLiveUrl() {
        return liveUrl;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setTechnologies(String technologies) {
        this.technologies = technologies;
    }

    public void setGithubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
    }

    public void setLiveUrl(String liveUrl) {
        this.liveUrl = liveUrl;
    }

    public String getTagline() {
        return tagline;
    }

    public void setTagline(String tagline) {
        this.tagline = tagline;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getContribution() {
        return contribution;
    }

    public void setContribution(String contribution) {
        this.contribution = contribution;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLiveLabel() {
        return liveLabel;
    }

    public void setLiveLabel(String liveLabel) {
        this.liveLabel = liveLabel;
    }
}