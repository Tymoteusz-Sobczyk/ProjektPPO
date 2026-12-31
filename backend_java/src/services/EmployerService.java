package services;

import models.Employer;
import repositories.IEmployerRepository;
import repositories.IUserRepository;

import java.time.LocalDate;
import java.util.List;

public class EmployerService implements IEmployerService {
    private final IEmployerRepository employerRepository;
    private final IUserRepository userRepository;

    public EmployerService(IEmployerRepository employerRepository, IUserRepository userRepository) {
        this.employerRepository = employerRepository;
        this.userRepository = userRepository;
    }

    public List<Employer> getAllEmployers(){
        return employerRepository.findAll();
    }

    public void addEmployer(String login, String password, String name, String surname, LocalDate birthday, String position){

    }
}
