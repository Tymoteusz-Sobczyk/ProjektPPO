package models;

import java.time.LocalDate;

public class Prisoner extends Person {

    private final LocalDate admissionDate;

    public Prisoner(int id, int userId, String name, String surname,
                    LocalDate birthday, boolean active, LocalDate admissionDate) {
        super(id, userId, name, surname, birthday, active);
        this.admissionDate = admissionDate;
    }

    public Prisoner(int userId, String name, String surname,
                    LocalDate birthday) {
        super(userId, name, surname, birthday);
        this.admissionDate = LocalDate.now();
    }

    @Override
    public String getRole() {
        return "PRISONER";
    }

    public LocalDate getAdmissionDate() {
        return admissionDate;
    }

    @Override
    public String toString() {
        return "Więzień #" + getId() + ": " + getFullName()
                + " (przyjęcie: " + admissionDate + ", aktywny: " + isActive() + ")";
    }
}