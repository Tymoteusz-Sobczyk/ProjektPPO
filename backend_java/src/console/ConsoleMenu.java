package console;

import exceptions.InvalidCredentialsException;
import models.User;
import models.UserRole;
import services.*;

import java.util.Scanner;

public class ConsoleMenu {

    private final Scanner scanner;
    private final IAuthService authService;
    private final IUserService userService;
    private final IEmployerService employerService;
    private final IPrisonerService prisonerService;
    private final ICellService cellService;
    private final ISentenceService sentenceService;
    private final ICrimeService crimeService;
    private final IDenunciationService denunciationService;
    private final IReportService reportService;
    private final IAuditLogService auditLogService;

    public ConsoleMenu(
            Scanner scanner,
            IAuthService authService,
            IUserService userService,
            IEmployerService employerService,
            IPrisonerService prisonerService,
            ICellService cellService,
            ISentenceService sentenceService,
            ICrimeService crimeService,
            IDenunciationService denunciationService,
            IReportService reportService,
            IAuditLogService auditLogService
    ) {
        this.scanner = scanner;
        this.authService = authService;
        this.userService = userService;
        this.employerService = employerService;
        this.prisonerService = prisonerService;
        this.cellService = cellService;
        this.sentenceService = sentenceService;
        this.crimeService = crimeService;
        this.denunciationService = denunciationService;
        this.reportService = reportService;
        this.auditLogService = auditLogService;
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
                new ConsoleAdmin(
                        scanner,
                        currentUser,
                        userService,
                        employerService,
                        prisonerService,
                        sentenceService,
                        cellService,
                        reportService,
                        denunciationService,
                        auditLogService
                ).menu();
            } else if (currentUser.getRole().equals(UserRole.EMPLOYEE)) {
                new ConsoleEmployee(
                        scanner,
                        currentUser,
                        employerService,
                        prisonerService,
                        cellService,
                        crimeService,
                        sentenceService,
                        denunciationService,
                        reportService
                ).menu();
            } else if (currentUser.getRole().equals(UserRole.PRISONER)) {
                new ConsolePrisoner(
                        scanner,
                        currentUser,
                        prisonerService,
                        cellService,
                        sentenceService,
                        crimeService,
                        denunciationService
                ).menu();
            }
        } catch (InvalidCredentialsException e) {
            System.out.println("Błąd logowania: " + e.getMessage());
        }
    }

}
