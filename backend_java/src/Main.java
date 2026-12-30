import config.DatabaseConfig;
import console.ConsoleMenu;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;
import repositories.CellRepository;
import repositories.ICellRepository;
import repositories.IPrisonerRepository;
import repositories.IUserRepository;
import repositories.PrisonerRepository;
import repositories.UserRepository;
import services.AuthService;
import services.IAuthService;
/*
public class Main {
    public static void main(String[] args) {
        try (Connection connection = DatabaseConfig.getConnection();
             Scanner scanner = new Scanner(System.in)) {

            IUserRepository userRepository = new UserRepository(connection);
            IPrisonerRepository prisonerRepository = new PrisonerRepository(connection);
            ICellRepository cellRepository = new CellRepository(connection);
            IAuthService authService = new AuthService(userRepository);

            ConsoleMenu menu = new ConsoleMenu(
                    scanner,
                    authService,
                    userRepository,
                    prisonerRepository,
                    cellRepository
            );
            menu.start();
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
        }
    }
}*/

import config.DatabaseConfig;
import console.ConsoleMenu;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        String sql = "SELECT current_database(), current_user";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            Scanner scanner = new Scanner(System.in);
            IUserRepository userRepository = new UserRepository(connection);
            IPrisonerRepository prisonerRepository = new PrisonerRepository(connection);
            ICellRepository cellRepository = new CellRepository(connection);
            IAuthService authService = new AuthService(userRepository);


            if (rs.next()) {
                ConsoleMenu menu = new ConsoleMenu(
                        scanner,
                        authService,
                        userRepository,
                        prisonerRepository,
                        cellRepository
                );
                menu.start();
            }
        } catch (SQLException e) {
            System.out.println("Błąd SQL: " + e.getMessage());
            e.printStackTrace();
        }
    }
}