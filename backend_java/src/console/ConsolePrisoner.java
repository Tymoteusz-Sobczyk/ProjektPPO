package console;

import models.User;
import services.*;

import java.util.Scanner;

public class ConsolePrisoner {

    private final Scanner scanner;
    private final User currentUser;
    private final IPrisonerService prisonerService;
    private final ICellService cellService;
    private final ISentenceService sentenceService;
    private final ICrimeService crimeService;
    private final IDenunciationService denunciationService;

    public ConsolePrisoner(
            Scanner scanner,
            User currentUser,
            IPrisonerService prisonerService,
            ICellService cellService,
            ISentenceService sentenceService,
            ICrimeService crimeService,
            IDenunciationService denunciationService
    ) {
        this.scanner = scanner;
        this.currentUser = currentUser;
        this.prisonerService = prisonerService;
        this.cellService = cellService;
        this.sentenceService = sentenceService;
        this.crimeService = crimeService;
        this.denunciationService = denunciationService;
    }

    public void menu() {
        while (true) {
            System.out.println("\n=== MENU WIĘŹNIA ===");
            System.out.println("1. Moje dane i obecna cela (profil / współlokatorzy)");
            System.out.println("2. Moje wyroki i przewinienia (status / ile czasu zostało)");
            System.out.println("3. Złóż donos (zgłoś incydent / anonimowo lub imiennie)");
            System.out.println("4. Moje zgłoszenia (status moich donosów)");
            System.out.println("0. Wyloguj");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> menuProfileAndCell();
                case "2" -> menuSentencesAndCrimes();
                case "3" -> menuSubmitDenunciation();
                case "4" -> menuMyDenunciations();
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }

    private void menuProfileAndCell() {
        while (true) {
            System.out.println("\n=== MOJE DANE I OBECNA CELA ===");
            System.out.println("1. Wyświetl mój profil");
            System.out.println("2. Sprawdź moją aktualną celę i współlokatorów");
            System.out.println("0. Wróć");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> System.out.println("[TODO] prisonerService.getPrisonerByUserId(currentUser.getId())");
                case "2" -> System.out.println("[TODO] cellService.getCurrentCellWithRoommates(prisonerId)");
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }

    private void menuSentencesAndCrimes() {
        while (true) {
            System.out.println("\n=== MOJE WYROKI I PRZEWINIENIA ===");
            System.out.println("1. Lista moich wyroków i łączny czas pozostały do odsiadki");
            System.out.println("2. Historia moich przewinień");
            System.out.println("0. Wróć");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> System.out.println("[TODO] sentenceService.getPrisonerSentencesSummary(prisonerId)");
                case "2" -> System.out.println("[TODO] crimeService.getCrimesByPrisonerId(prisonerId)");
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }

    private void menuSubmitDenunciation() {
        while (true) {
            System.out.println("\n=== ZŁÓŻ DONOS ===");
            System.out.println("1. Złóż donos imienny");
            System.out.println("2. Złóż donos anonimowy");
            System.out.println("0. Wróć");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> System.out.println("[TODO] denunciationService.submitDenunciation(prisonerId, reportedId, description)");
                case "2" -> System.out.println("[TODO] denunciationService.submitDenunciation(null, reportedId, description)");
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }

    private void menuMyDenunciations() {
        while (true) {
            System.out.println("\n=== MOJE ZGŁOSZENIA ===");
            System.out.println("1. Sprawdź status moich donosów");
            System.out.println("0. Wróć");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> System.out.println("[TODO] denunciationService.getDenunciationsByReporterId(prisonerId)");
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }
        }
    }
}
