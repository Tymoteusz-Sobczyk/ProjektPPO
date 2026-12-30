package console;

import java.util.Scanner;

public class ConsoleAdmin {
    public static void menu (Scanner scanner){
        while (true) {
            System.out.println("\n=== MENU ADMINISTRATORA ===");
            System.out.println("1. Użytkownicy (lista / aktywacja / zmiana roli)");
            System.out.println("2. Pracownicy (lista / dodanie)");
            System.out.println("3. Więźniowie i wyroki (lista / status wyroku)");
            System.out.println("4. Cele (lista / zmiana statusu)");
            System.out.println("5. Raporty i donosy (podgląd)");
            System.out.println("6. Audit logs (podgląd)");
            System.out.println("0. Wyloguj");
            System.out.print("Wybor: ");

            String choice = scanner.nextLine().trim();
            /*
            switch (choice) {
                case "1" -> ;
                case "2" -> ;
                case "3" -> ;
                case "4" -> ;
                case "5" -> ;
                case "6" -> ;
                case "7" -> ;
                case "0" -> {
                    return;
                }
                default -> System.out.println("Niepoprawna opcja.");
            }*/
        }
    }
}
