package models;

import java.time.LocalDateTime;

public class Report {

    private int id;
    private String title;
    private String description;
    private String reportType;
    private Integer generatedBy;
    private LocalDateTime createdAt;

    public Report(int id, String title, String description, String reportType,
                  Integer generatedBy, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.reportType = reportType;
        this.generatedBy = generatedBy;
        this.createdAt = createdAt;
    }

    public Report(String title, String description, String reportType, Integer generatedBy) {
        this.title = title;
        this.description = description;
        this.reportType = reportType;
        this.generatedBy = generatedBy;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getReportType() { return reportType; }
    public Integer getGeneratedBy() { return generatedBy; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setReportType(String reportType) { this.reportType = reportType; }

    @Override
    public String toString() {
        return "Raport #" + id + ": [" + reportType + "] " + title
                + " (autor : " + generatedBy + ", utorzono : " + createdAt + ")";
    }
}