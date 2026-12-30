package models;

import java.time.LocalDateTime;

public class Denunciation {

    private int id;
    private Integer reporterId;
    private int reportedPrisonerId;
    private String description;
    private LocalDateTime createdAt;
    private DenunciationStatus status;
    private Integer reviewedBy;

    public Denunciation(int id, Integer reporterId, int reportedPrisonerId, String description, LocalDateTime createdAt, DenunciationStatus status, Integer reviewedBy) {
        this.id = id;
        this.reporterId = reporterId;
        this.reportedPrisonerId = reportedPrisonerId;
        this.description = description;
        this.createdAt = createdAt;
        this.status = status;
        this.reviewedBy = reviewedBy;
    }

    public Denunciation(Integer reporterId, int reportedPrisonerId, String description) {
        this.reporterId = reporterId;
        this.reportedPrisonerId = reportedPrisonerId;
        this.description = description;
        this.reviewedBy = null;
    }

    public int getId() { return id; }
    public Integer getReporterId() { return reporterId; }
    public int getReportedPrisonerId() { return reportedPrisonerId; }
    public String getDescription() { return description; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public DenunciationStatus getStatus() { return status; }
    public Integer getReviewedBy() { return reviewedBy; }

    @Override
    public String toString() {
        return "Donos #" + id + ": zagłaszający #" + reporterId
                + " -> więzień #" + reportedPrisonerId
                + " (" + status + ", data utworzenia: " + createdAt + ", rozpatrzył: =" + reviewedBy + ")";
    }
}