package models;

import java.time.LocalDate;

public class Employer extends Person {

    private String position;

    public Employer(int id, int userId, String name, String surname,
                    LocalDate birthday, boolean active, String position) {
        super(id, userId, name, surname, birthday, active);
        this.position = position;
    }

    public Employer(int userId, String name, String surname,
                    LocalDate birthday, String position) {
        super(userId, name, surname, birthday);
        this.position = position;
    }

    @Override
    public String getRole() {
        return "EMPLOYEE";
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return "Pracownik #" + getId() + ": " + getFullName()
                + " (stanowisko: " + position + ", actywny: " + isActive() + ")";
    }
}