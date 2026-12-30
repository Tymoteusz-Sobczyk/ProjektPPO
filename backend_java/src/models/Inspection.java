package models;

import java.time.LocalDateTime;

public class Inspection {

    private int id;
    private int cellId;
    private int employerId;
    private LocalDateTime inspectionDate;
    private String notes;
    private InspectionStatus status;

    public Inspection(int id, int cellId, int employerId, LocalDateTime inspectionDate,
                      String notes, InspectionStatus status) {
        this.id = id;
        this.cellId = cellId;
        this.employerId = employerId;
        this.inspectionDate = inspectionDate;
        this.notes = notes;
        this.status = status;
    }

    public Inspection(int cellId, int employerId, String notes, InspectionStatus status) {
        this.cellId = cellId;
        this.employerId = employerId;
        this.notes = notes;
        this.status = status;
    }

    public int getId() { return id; }
    public int getCellId() { return cellId; }
    public int getEmployerId() { return employerId; }
    public LocalDateTime getInspectionDate() { return inspectionDate; }
    public String getNotes() { return notes; }
    public InspectionStatus getStatus() { return status; }

    public void setNotes(String notes) { this.notes = notes; }
    public void setStatus(InspectionStatus status) { this.status = status; }

    @Override
    public String toString() {
        return "Inspekcja #" + id + ": cela #" + cellId
                + " (pracownik #" + employerId + ", " + status + ", data: " + inspectionDate + ")";
    }
}