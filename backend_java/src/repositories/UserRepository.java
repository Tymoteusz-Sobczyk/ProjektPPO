package repositories;

import models.User;
import models.UserRole;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class UserRepository implements IUserRepository {

    private final Connection connection;

    public UserRepository(Connection connection) {
        this.connection = connection;
    }

    public User login(String login, String password) {
        String sql = """
            SELECT u.*, r.name AS role_name
            FROM users u
            JOIN roles r ON u.role_id = r.id
            WHERE u.login = ? AND u.password = ?
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, login);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                return null;
            }

            UserRole role = UserRole.valueOf(rs.getString("role_name").toUpperCase());
            var createdAt = rs.getTimestamp("created_at") != null
                    ? rs.getTimestamp("created_at").toLocalDateTime()
                    : null;

            return new User(
                    rs.getInt("id"),
                    rs.getString("login"),
                    rs.getString("password"),
                    role,
                    rs.getBoolean("active"),
                    createdAt
            );
        } catch (SQLException e) {
            System.out.println("Błąd SQL: " + e.getMessage());
            return null;
        }
    }
}