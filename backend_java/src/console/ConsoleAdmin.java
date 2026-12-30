package console;

import java.util.Scanner;

public class ConsoleAdmin {

    public static void menu(Scanner scanner) {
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
                case "1" -> menuUsers(scanner);
                case "2" -> menuEmployees(scanner);
                case "3" -> menuPrisonersAndSentences(scanner);
                case "4" -> menuCells(scanner);
                case "5" -> menuReportsAndDenunciations(scanner);
                case "6" -> menuAuditLogs(scanner);
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }

    private static void menuUsers(Scanner scanner) {
        while (true) {
            System.out.println("\n=== UŻYTKOWNICY ===");
            System.out.println("1. Lista użytkowników");
            System.out.println("2. Aktywuj / dezaktywuj konto");
            System.out.println("3. Zmień rolę użytkownika");
            System.out.println("4. Zmień hasło użytkownika");
            System.out.println("0. Wróć");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> System.out.println("[TODO] userService.getAllUsers()");
                case "2" -> System.out.println("[TODO] userService.toggleUserActive(userId)");
                case "3" -> System.out.println("[TODO] userService.changeUserRole(userId, newRole)");
                case "4" -> System.out.println("[TODO] userService.changeUserPassword(userId, newPassword)");
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }

    private static void menuEmployees(Scanner scanner) {
        while (true) {
            System.out.println("\n=== PRACOWNICY ===");
            System.out.println("1. Lista pracowników");
            System.out.println("2. Dodaj nowego pracownika");
            System.out.println("0. Wróć");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> System.out.println("[TODO] employerService.getAllEmployers()");
                case "2" -> System.out.println("[TODO] employerService.addEmployer(...)");
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }

    private static void menuPrisonersAndSentences(Scanner scanner) {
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

    private static void menuCells(Scanner scanner) {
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

    private static void menuReportsAndDenunciations(Scanner scanner) {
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

    private static void menuAuditLogs(Scanner scanner) {
        while (true) {
            System.out.println("\n=== AUDIT LOGS ===");
            System.out.println("1. Pokaż wszystkie logi audytowe");
            System.out.println("2. Filtruj logi po użytkowniku");
            System.out.println("0. Wróć");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> System.out.println("[TODO] auditLogService.getAllLogs()");
                case "2" -> System.out.println("[TODO] auditLogService.getLogsByUserId(userId)");
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }
}
