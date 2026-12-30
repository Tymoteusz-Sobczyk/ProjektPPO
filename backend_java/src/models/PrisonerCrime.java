package models;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class PrisonerCrime {

    private int id;
    private int prisonerId;
    private int crimeId;
    private LocalDate crimeDate;
    private String description;
    private Integer recordedBy;
    private LocalDateTime createdAt;

    public PrisonerCrime(int id, int prisonerId, int crimeId, LocalDate crimeDate,
                         String description, Integer recordedBy, LocalDateTime createdAt) {
        this.id = id;
        this.prisonerId = prisonerId;
        this.crimeId = crimeId;
        this.crimeDate = crimeDate;
        this.description = description;
        this.recordedBy = recordedBy;
        this.createdAt = createdAt;
    }

    public PrisonerCrime(int prisonerId, int crimeId, LocalDate crimeDate,
                         String description, Integer recordedBy) {
        this.prisonerId = prisonerId;
        this.crimeId = crimeId;
        this.crimeDate = crimeDate;
        this.description = description;
        this.recordedBy = recordedBy;
    }

    public int getId() { return id; }
    public int getPrisonerId() { return prisonerId; }
    public int getCrimeId() { return crimeId; }
    public LocalDate getCrimeDate() { return crimeDate; }
    public String getDescription() { return description; }
    public Integer getRecordedBy() { return recordedBy; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setDescription(String description) { this.description = description; }
    public void setRecordedBy(Integer recordedBy) { this.recordedBy = recordedBy; }

    @Override
    public String toString() {
        return "Przestępsto więźnia #" + id + ": więzień #" + prisonerId
                + " - przestępstwo #" + crimeId + " (" + crimeDate
                + ", zapisał : " + recordedBy + ")";
    }
}