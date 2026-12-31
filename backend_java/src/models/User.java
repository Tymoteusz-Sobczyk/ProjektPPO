package models;

import java.time.LocalDateTime;

public class User {

    private int id;
    private String login;
    private String password;
    private UserRole role;
    private boolean active;
    private LocalDateTime createdAt;

    public User (int id, String login, String password, UserRole role, boolean active, LocalDateTime createdAt) {
        this.id = id;
        this.login = login;
        this.password = password;
        this.role = role;
        this.active = active;
        this.createdAt = createdAt;
    }

    public User (String login, String password, UserRole role, boolean active) {
        this.login = login;
        this.password = password;
        this.role = role;
        this.active = active;
    }

    public int getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public UserRole getRole() {
        return role;
    }

    public boolean isActive() {
        return active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return String.format("Użytkownik nr.%-3d %-22s rola: %-10s aktywny: %s",
                id,
                login + ",",
                role + ",",
                active
        );
    }
}
