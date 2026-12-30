package console;

import java.util.Scanner;

import exceptions.InvalidCredentialsException;
import models.*;
import repositories.ICellRepository;
import repositories.IPrisonerRepository;
import repositories.IUserRepository;
import services.*;

public class ConsoleMenu {

    private final Scanner scanner;
    private final IAuthService authService;
    private final IUserRepository userRepository;
    private final IPrisonerRepository prisonerRepository;
    private final ICellRepository cellRepository;

    public ConsoleMenu(
            Scanner scanner,
            IAuthService authService,
            IUserRepository userRepository,
            IPrisonerRepository prisonerRepository,
            ICellRepository cellRepository
    ) {
        this.scanner = scanner;
        this.authService = authService;
        this.userRepository = userRepository;
        this.prisonerRepository = prisonerRepository;
        this.cellRepository = cellRepository;
    }

    public void start() {
        while (true) {
            System.out.println("\n=== SYSTEM WIĘZIENNY ===");
            System.out.println("1. Zaloguj");
            System.out.println("0. Zamknij");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> handleLogin();
                case "0" -> {
                    System.out.println("Koniec.");
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }

    private void handleLogin() {
        System.out.print("Login: ");
        String login = scanner.nextLine().trim();
        System.out.print("Haslo: ");
        String password = scanner.nextLine().trim();

        try {
            User currentUser = authService.login(login, password);

            if (currentUser.getRole().equals(UserRole.ADMIN)) {
                ConsoleAdmin.menu(scanner);
            } else if (currentUser.getRole().equals(UserRole.EMPLOYEE)) {
                ConsoleEmployee.menu(scanner);
            } else if (currentUser.getRole().equals(UserRole.PRISONER)) {
                ConsolePrisoner.menu(scanner);
            }
        } catch (InvalidCredentialsException e) {
            System.out.println("Błąd logowania: " + e.getMessage());
        }
    }

}