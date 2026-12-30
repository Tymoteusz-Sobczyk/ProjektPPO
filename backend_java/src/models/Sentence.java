package models;

import java.time.LocalDate;

public class Sentence {

    private int id;
    private int prisonerId;
    private int totalMonths;
    private LocalDate startDate;
    private LocalDate endDate;
    private SentenceStatus status;

    public Sentence(int id, int prisonerId, int totalMonths, LocalDate startDate,
                    LocalDate endDate, SentenceStatus status) {
        this.id = id;
        this.prisonerId = prisonerId;
        this.totalMonths = totalMonths;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    public Sentence(int prisonerId, int totalMonths, LocalDate startDate, LocalDate endDate) {
        this.prisonerId = prisonerId;
        this.totalMonths = totalMonths;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public int getId() { return id; }
    public int getPrisonerId() { return prisonerId; }
    public int getTotalMonths() { return totalMonths; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public SentenceStatus getStatus() { return status; }

    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public void setStatus(SentenceStatus status) { this.status = status; }

    @Override
    public String toString() {
        String period = (endDate == null) ? startDate + " - otwarty" : startDate + " - " + endDate;
        return "Wyrok #" + id + ": więzień #" + prisonerId
                + " (" + totalMonths + " mies., " + period + ", " + status + ")";
    }
}