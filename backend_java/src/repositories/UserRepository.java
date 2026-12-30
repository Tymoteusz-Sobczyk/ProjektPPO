package repositories;

import models.User;
import models.UserRole;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserRepository extends Repository<User, Integer> implements IUserRepository {

    public UserRepository(Connection connection) {
        super(connection, "users");
    }

    @Override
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

            return mapRow(rs);
        } catch (SQLException e) {
            System.out.println("Błąd SQL: " + e.getMessage());
            return null;
        }
    }

    @Override
    protected User mapRow(ResultSet rs) throws SQLException {
        UserRole role = switch (rs.getInt("role_id")) {
            case 1 -> UserRole.ADMIN;
            case 2 -> UserRole.EMPLOYEE;
            default -> UserRole.PRISONER;
        };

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
    }


    @Override
    public User save(User entity) {
        String sql = "INSERT INTO users (login, password, role_id, active) VALUES (?, ?, (SELECT id FROM roles WHERE name = ?), ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, entity.getLogin());
            ps.setString(2, entity.getPassword());
            ps.setString(3, entity.getRole().name());
            ps.setBoolean(4, entity.isActive());

            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            System.out.println("Błąd SQL: " + e.getMessage());
            return null;
        }
    }

    @Override
    public void updateActive(int userId, boolean active) {
        String sql = "UPDATE users SET active = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setBoolean(1, active);
            ps.setInt(2, userId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Błąd SQL: " + e.getMessage());
        }
    }

    @Override
    public void updatePassword(int userId, String newPassword) {
        String sql = "UPDATE users SET password = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, newPassword);
            ps.setInt(2, userId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Błąd SQL: " + e.getMessage());
        }
    }

    @Override
    public void updateRole(int userId, UserRole newRole) {
        String sql = "UPDATE users SET role_id = (SELECT id FROM roles WHERE name = ?) WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, newRole.name());
            ps.setInt(2, userId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Błąd SQL: " + e.getMessage());
        }
    }


}
