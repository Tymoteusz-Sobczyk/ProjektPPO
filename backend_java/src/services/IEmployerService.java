package services;

import models.Employer;

import java.time.LocalDate;
import java.util.List;

public interface IEmployerService {
    List<Employer> getAllEmployers();
    void addEmployer(String login, String password, String name, String surname, LocalDate birthday, String position);
}
