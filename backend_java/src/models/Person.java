package models;

import java.time.LocalDate;
import java.time.Period;

public abstract class Person {

    private int id;
    private int userId;
    private String name;
    private String surname;
    private LocalDate birthday;
    private boolean active;

    protected Person(int id, int userId, String name, String surname, LocalDate birthday, boolean active) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.surname = surname;
        this.birthday = birthday;
        this.active = active;
    }

    protected Person(int userId, String name, String surname, LocalDate birthday) {
        this.userId = userId;
        this.name = name;
        this.surname = surname;
        this.birthday = birthday;
        this.active = true;
    }

    public String getFullName() {
        return name + " " + surname;
    }

    public int getAge() {
        if (birthday == null) {
            return 0;
        }
        return Period.between(birthday, LocalDate.now()).getYears();
    }

    public abstract String getRole();

    public int getId() { return id; }
    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getSurname() { return surname; }
    public LocalDate getBirthday() { return birthday; }
    public boolean isActive() { return active; }

    public void setActive(boolean active) { this.active = active; }

    @Override
    public String toString() {
        return getRole() + " #" + id + ": " + getFullName()
                + " (Identyfikator:" + userId + ", aktywny:" + active + ")";
    }
}