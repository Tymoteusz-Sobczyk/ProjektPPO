package console;

import models.*;
import services.*;

import java.time.LocalDate;
import java.util.Scanner;

public class ConsoleAdmin {

    private final Scanner scanner;
    private final User currentUser;
    private final IUserService userService;
    private final IEmployerService employerService;
    private final IPrisonerService prisonerService;
    private final ISentenceService sentenceService;
    private final ICellService cellService;
    private final IReportService reportService;
    private final IDenunciationService denunciationService;
    private final IAuditLogService auditLogService;

    public ConsoleAdmin(
            Scanner scanner,
            User currentUser,
            IUserService userService,
            IEmployerService employerService,
            IPrisonerService prisonerService,
            ISentenceService sentenceService,
            ICellService cellService,
            IReportService reportService,
            IDenunciationService denunciationService,
            IAuditLogService auditLogService
    ) {
        this.scanner = scanner;
        this.currentUser = currentUser;
        this.userService = userService;
        this.employerService = employerService;
        this.prisonerService = prisonerService;
        this.sentenceService = sentenceService;
        this.cellService = cellService;
        this.reportService = reportService;
        this.denunciationService = denunciationService;
        this.auditLogService = auditLogService;
    }

    public void menu() {
        while (true) {
            System.out.println("\n=== MENU ADMINISTRATORA ===");
            System.out.println("1. Użytkownicy (lista / aktywacja / zmiana roli / zmiana hasła)");
            System.out.println("2. Pracownicy (lista / dodanie)");
            System.out.println("3. Więźniowie i wyroki (lista / status wyroku)");
            System.out.println("4. Cele (lista / zmiana statusu)");
            System.out.println("5. Raporty i donosy (podgląd)");
            System.out.println("6. Audit logs (podgląd)");
            System.out.println("0. Wyloguj");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> menuUsers();
                case "2" -> menuEmployees();
                case "3" -> menuPrisonersAndSentences();
                case "4" -> menuCells();
                case "5" -> menuReportsAndDenunciations();
                case "6" -> menuAuditLogs();
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }

    private void menuUsers() {
        while (true) {
            System.out.println("\n=== UŻYTKOWNICY ===");
            System.out.println("1. Lista użytkowników");
            System.out.println("2. Aktywuj / dezaktywuj konto");
            System.out.println("3. Zmień rolę użytkownika");
            System.out.println("4. Zmień hasło użytkownika");
            System.out.println("0. Wróć");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> userService.getAllUsers().forEach(System.out::println);
                    case "2" -> {
                        System.out.print("Podaj ID użytkownika: ");
                        int userId = Integer.parseInt(scanner.nextLine().trim());
                        userService.toggleUserActive(userId);
                        System.out.println("Zmieniono status aktywności konta.");
                    }
                    case "3" -> {
                        System.out.print("Podaj ID użytkownika: ");
                        int userId = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Nowa rola (ADMIN / EMPLOYEE): ");
                        UserRole newRole = UserRole.valueOf(scanner.nextLine().trim().toUpperCase());
                        userService.changeUserRole(userId, newRole);
                        System.out.println("Zmieniono rolę użytkownika.");
                    }
                    case "4" -> {
                        System.out.print("Podaj ID użytkownika: ");
                        int userId = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Podaj nowe hasło: ");
                        String newPassword = scanner.nextLine().trim();
                        userService.changeUserPassword(userId, newPassword);
                        System.out.println("Hasło zostało zaktualizowane.");
                    }
                    case "0" -> {
                        return;
                    }
                    default -> System.out.println("Niepoprawna opcja.");
                }
            } catch (Exception e) {
                System.out.println("Błąd: " + e.getMessage());
            }
        }
    }


    private void menuEmployees() {
        while (true) {
            System.out.println("\n=== PRACOWNICY ===");
            System.out.println("1. Lista pracowników");
            System.out.println("2. Dodaj nowego pracownika");
            System.out.println("0. Wróć");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> System.out.println("[TODO] employerService.getAllEmployers()");
                case "2" -> {
                    System.out.print("Login: ");
                    String login = scanner.nextLine().trim();
                    System.out.print("Hasło: ");
                    String password = scanner.nextLine().trim();
                    System.out.print("Imię: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Nazwisko: ");
                    String surname = scanner.nextLine().trim();
                    System.out.print("Data urodzenia (RRRR-MM-DD): ");
                    LocalDate birthday = LocalDate.parse(scanner.nextLine().trim());
                    System.out.print("Stanowisko: ");
                    String position = scanner.nextLine().trim();

                    try {
                        employerService.addEmployer(login, password, name, surname, birthday, position);
                        System.out.println("Dodano pracownika!");
                    } catch (Exception e) {
                        System.out.println("Błąd: " + e.getMessage());
                    }
                }
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }

    private void menuPrisonersAndSentences() {
        while (true) {
            System.out.println("\n=== WIĘŹNIOWIE I WYROKI ===");
            System.out.println("1. Lista więźniów");
            System.out.println("2. Lista wyroków");
            System.out.println("3. Zmień status wyroku (active / completed / suspended)");
            System.out.println("0. Wróć");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> System.out.println("[TODO] prisonerService.getAllPrisoners()");
                case "2" -> System.out.println("[TODO] sentenceService.getAllSentences()");
                case "3" -> System.out.println("[TODO] sentenceService.updateSentenceStatus(sentenceId, newStatus)");
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }

    private void menuCells() {
        while (true) {
            System.out.println("\n=== CELE ===");
            System.out.println("1. Lista wszystkich cel");
            System.out.println("2. Zmień status celi (available / occupied / maintenance)");
            System.out.println("0. Wróć");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> System.out.println("[TODO] cellService.getAllCells()");
                case "2" -> System.out.println("[TODO] cellService.updateCellStatus(cellId, newStatus)");
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }

    private void menuReportsAndDenunciations() {
        while (true) {
            System.out.println("\n=== RAPORTY I DONOSY ===");
            System.out.println("1. Podgląd wszystkich raportów");
            System.out.println("2. Podgląd wszystkich donosów");
            System.out.println("0. Wróć");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> System.out.println("[TODO] reportService.getAllReports()");
                case "2" -> System.out.println("[TODO] denunciationService.getAllDenunciations()");
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }

    private void menuAuditLogs() {
        while (true) {
            System.out.println("\n=== AUDIT LOGS ===");
            System.out.println("1. Pokaż wszystkie logi audytowe");
            System.out.println("2. Filtruj logi po użytkowniku");
            System.out.println("0. Wróć");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> auditLogService.getAllLogs().forEach(System.out::println);
                case "2" -> {
                    System.out.println("Podaj ID użytkownika: ");
                    int userID = Integer.parseInt(scanner.nextLine().trim());
                    auditLogService.getLogsByUserId(userID).forEach(System.out::println);
                }
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }
}
