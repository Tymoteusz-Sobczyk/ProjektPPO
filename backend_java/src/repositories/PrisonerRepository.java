package repositories;

import models.Prisoner;

import java.sql.*;
import java.util.Optional;

public class PrisonerRepository extends Repository<Prisoner, Integer> implements IPrisonerRepository {

    public PrisonerRepository(Connection connection) {
        super(connection, "prisoners");
    }

    @Override
    protected Prisoner mapRow(ResultSet rs) throws SQLException {
        return new Prisoner(
                rs.getInt("id"),
                rs.getInt("user_id"),
                rs.getString("name"),
                rs.getString("surname"),
                rs.getDate("birthday").toLocalDate(),
                rs.getBoolean("active"),
                rs.getDate("admission_date") != null ? rs.getDate("admission_date").toLocalDate() : null
        );
    }

    @Override
    public Prisoner save(Prisoner entity) {
        String sql = "INSERT INTO prisoners (user_id, name, surname, birthday, active) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, entity.getUserId());
            ps.setString(2, entity.getName());
            ps.setString(3, entity.getSurname());
            ps.setDate(4, Date.valueOf(entity.getBirthday()));
            ps.setBoolean(5, entity.isActive());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            System.out.println("Błąd SQL podczas zapisu więźnia: " + e.getMessage());
            return null;
        }
    }

    @Override
    public Optional<Prisoner> findByUserId(int userId) {
        String sql = "SELECT * FROM prisoners WHERE user_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return Optional.of(mapRow(rs));
            }
        } catch (SQLException e) {
            System.out.println("Błąd SQL w findByUserId (prisoners): " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public void updateActive(int prisonerId, boolean active) {
        String sql = "UPDATE prisoners SET active = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setBoolean(1, active);
            ps.setInt(2, prisonerId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Błąd SQL w updateActive (prisoners): " + e.getMessage());
        }
    }
}
