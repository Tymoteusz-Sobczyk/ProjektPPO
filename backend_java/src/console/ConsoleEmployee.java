package console;

import models.User;
import services.*;

import java.util.Scanner;

public class ConsoleEmployee {

    private final Scanner scanner;
    private final User currentUser;
    private final IEmployerService employerService;
    private final IPrisonerService prisonerService;
    private final ICellService cellService;
    private final ICrimeService crimeService;
    private final ISentenceService sentenceService;
    private final IDenunciationService denunciationService;
    private final IReportService reportService;

    public ConsoleEmployee(
            Scanner scanner,
            User currentUser,
            IEmployerService employerService,
            IPrisonerService prisonerService,
            ICellService cellService,
            ICrimeService crimeService,
            ISentenceService sentenceService,
            IDenunciationService denunciationService,
            IReportService reportService
    ) {
        this.scanner = scanner;
        this.currentUser = currentUser;
        this.employerService = employerService;
        this.prisonerService = prisonerService;
        this.cellService = cellService;
        this.crimeService = crimeService;
        this.sentenceService = sentenceService;
        this.denunciationService = denunciationService;
        this.reportService = reportService;
    }

    public void menu() {
        while (true) {
            System.out.println("\n=== MENU PRACOWNIKA ===");
            System.out.println("1. Więźniowie (lista / wyszukaj / dodaj nowego)");
            System.out.println("2. Przypisanie do celi (przypisz / przenieś więźnia / wolne cele)");
            System.out.println("3. Przewinienia i wyroki (dodaj przewinienie / nadaj wyrok)");
            System.out.println("4. Inspekcje cel (dodaj protokół inspekcji / historia)");
            System.out.println("5. Donosy (przegląd oczekujących / rozpatrz lub odrzuć)");
            System.out.println("6. Raporty (wygeneruj raport obłożenia lub wyroków)");
            System.out.println("0. Wyloguj");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> menuPrisoners();
                case "2" -> menuCells();
                case "3" -> menuCrimesAndSentences();
                case "4" -> menuInspections();
                case "5" -> menuDenunciations();
                case "6" -> menuReports();
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }

    private void menuPrisoners() {
        while (true) {
            System.out.println("\n=== WIĘŹNIOWIE ===");
            System.out.println("1. Lista");
            System.out.println("2. Wyszukaj");
            System.out.println("3. Dodaj nowego");
            System.out.println("0. Wróć");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> System.out.println("[TODO] prisonerService.getAllPrisoners()");
                case "2" -> System.out.println("[TODO] prisonerService.findPrisonersBySurname(surname)");
                case "3" -> System.out.println("[TODO] prisonerService.addPrisoner(...)");
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }

    private void menuCells() {
        while (true) {
            System.out.println("\n=== PRZYPISANIE DO CELI ===");
            System.out.println("1. Przypisz więźnia do celi");
            System.out.println("2. Przenieś więźnia do innej celi");
            System.out.println("3. Pokaż wolne cele");
            System.out.println("0. Wróć");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> System.out.println("[TODO] cellService.assignPrisonerToCell(prisonerId, cellId)");
                case "2" -> System.out.println("[TODO] cellService.transferPrisoner(prisonerId, newCellId)");
                case "3" -> System.out.println("[TODO] cellService.getAvailableCells()");
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }

    private void menuCrimesAndSentences() {
        while (true) {
            System.out.println("\n=== PRZEWINIENIA I WYROKI ===");
            System.out.println("1. Dodaj przewinienie więźniowi");
            System.out.println("2. Nadaj / zaktualizuj wyrok");
            System.out.println("0. Wróć");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> System.out.println("[TODO] crimeService.recordCrime(...)");
                case "2" -> System.out.println("[TODO] sentenceService.addSentence(...)");
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }

    private void menuInspections() {
        while (true) {
            System.out.println("\n=== INSPEKCJE CEL ===");
            System.out.println("1. Dodaj protokół inspekcji");
            System.out.println("2. Historia inspekcji");
            System.out.println("0. Wróć");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> System.out.println("[TODO] cellService.addInspection(...)");
                case "2" -> System.out.println("[TODO] cellService.getAllInspections()");
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }

    private void menuDenunciations() {
        while (true) {
            System.out.println("\n=== DONOSY ===");
            System.out.println("1. Pokaż oczekujące donosy");
            System.out.println("2. Rozpatrz / odrzuć donos");
            System.out.println("0. Wróć");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> System.out.println("[TODO] denunciationService.getPendingDenunciations()");
                case "2" -> System.out.println("[TODO] denunciationService.reviewDenunciation(id, status, employerId)");
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }

    private void menuReports() {
        while (true) {
            System.out.println("\n=== RAPORTY ===");
            System.out.println("1. Generuj raport obłożenia cel");
            System.out.println("2. Generuj raport aktywnych wyroków");
            System.out.println("0. Wróć");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> System.out.println("[TODO] reportService.generateReport(OCCUPANCY, employerId)");
                case "2" -> System.out.println("[TODO] reportService.generateReport(ACTIVE_SENTENCES, employerId)");
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }
}
