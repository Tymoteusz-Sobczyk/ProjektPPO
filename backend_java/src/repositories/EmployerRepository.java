package repositories;

import models.Employer;

import java.sql.*;
import java.util.Optional;

public class EmployerRepository extends Repository<Employer, Integer> implements IEmployerRepository {

    public EmployerRepository(Connection connection) {
        super(connection, "employers");
    }

    @Override
    protected Employer mapRow(ResultSet rs) throws SQLException {
        return new Employer(
                rs.getInt("id"),
                rs.getInt("user_id"),
                rs.getString("name"),
                rs.getString("surname"),
                rs.getDate("birthday").toLocalDate(),
                rs.getBoolean("active"),
                rs.getString("position")
        );
    }

    @Override
    public Employer save(Employer entity) {
        String sql = "INSERT INTO employers (user_id, name, surname, birthday, position, active) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, entity.getUserId());
            ps.setString(2, entity.getName());
            ps.setString(3, entity.getSurname());
            ps.setDate(4, Date.valueOf(entity.getBirthday()));
            ps.setString(5, entity.getPosition());
            ps.setBoolean(6, entity.isActive());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            System.out.println("Błąd SQL podczas zapisu pracownika: " + e.getMessage());
            return null;
        }
    }

    @Override
    public Optional<Employer> findByUserId(int userId) {
        String sql = "SELECT * FROM employers WHERE user_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return Optional.of(mapRow(rs));
            }
        } catch (SQLException e) {
            System.out.println("Błąd SQL w findByUserId (employers): " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public void updateActive(int employerId, boolean active) {
        String sql = "UPDATE employers SET active = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setBoolean(1, active);
            ps.setInt(2, employerId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Błąd SQL w updateActive (employers): " + e.getMessage());
        }
    }
}
