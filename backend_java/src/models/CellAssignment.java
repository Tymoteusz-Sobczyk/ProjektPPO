package models;

import java.time.LocalDate;

public class CellAssignment {

    private int id;
    private int prisonerId;
    private int cellId;
    private LocalDate startDate;
    private LocalDate endDate;


    public CellAssignment (int id, int prisonerId, int cellId, LocalDate startDate, LocalDate endDate){
        this.id = id;
        this.prisonerId = prisonerId;
        this.cellId = cellId;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public CellAssignment (int prisonerId, int cellId, LocalDate endDate){
        this.prisonerId = prisonerId;
        this.cellId = cellId;
        this.endDate = endDate;
    }

    public int getId() {return id;}
    public int getPrisonerId() {return prisonerId;}
    public int getCellId() {return cellId;}
    public LocalDate getStartDate() {return startDate;}
    public LocalDate getEndDate() {return endDate;}

    public boolean isActive() { return endDate == null; }

    @Override
    public String toString() {
        String period = (endDate == null) ? startDate + " - active" : startDate + " - " + endDate;
        return "CellAssignment #" + id + ": prisoner #" + prisonerId
                + " -> cell #" + cellId + " (" + period + ")";
    }
}
