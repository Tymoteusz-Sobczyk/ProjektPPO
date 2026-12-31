import config.DatabaseConfig;
import console.ConsoleMenu;
import repositories.*;
import services.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String sql = "SELECT current_database(), current_user";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            Scanner scanner = new Scanner(System.in);

            IAuditLogRepository auditLogRepository = new AuditLogRepository(connection);
            IAuditLogService auditLogService = new AuditLogService(auditLogRepository);

            IUserRepository userRepository = new UserRepository(connection);
            IAuthService authService = new AuthService(userRepository);
            IUserService userService = new UserService(userRepository);

            IEmployerRepository employerRepository = new EmployerRepository(connection);
            IEmployerService employerService = new EmployerService(employerRepository, userRepository);

            IPrisonerRepository prisonerRepository = new PrisonerRepository(connection);
            IPrisonerService prisonerService = new PrisonerService(prisonerRepository, userRepository);

            ICellRepository cellRepository = new CellRepository(connection);
            IInspectionRepository inspectionRepository = new InspectionRepository(connection);
            ICellService cellService = new CellService(cellRepository, inspectionRepository);

            ISentenceRepository sentenceRepository = new SentenceRepository(connection);
            ISentenceService sentenceService = new SentenceService(sentenceRepository);

            ICrimeRepository crimeRepository = new CrimeRepository(connection);
            ICrimeService crimeService = new CrimeService(crimeRepository);

            IDenunciationRepository denunciationRepository = new DenunciationRepository(connection);
            IDenunciationService denunciationService = new DenunciationService(denunciationRepository);

            IReportRepository reportRepository = new ReportRepository(connection);
            IReportService reportService = new ReportService(reportRepository);

            if (rs.next()) {
                ConsoleMenu menu = new ConsoleMenu(
                        scanner,
                        authService,
                        userService,
                        employerService,
                        prisonerService,
                        cellService,
                        sentenceService,
                        crimeService,
                        denunciationService,
                        reportService,
                        auditLogService
                );
                menu.start();
            }
        } catch (SQLException e) {
            System.out.println("Błąd SQL: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
