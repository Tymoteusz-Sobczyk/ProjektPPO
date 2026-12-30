package repositories;

import models.Sentence;
import models.SentenceStatus;

import java.sql.*;

public class SentenceRepository extends Repository<Sentence, Integer> implements ISentenceRepository {

    public SentenceRepository(Connection connection) {
        super(connection, "sentences");
    }

    @Override
    protected Sentence mapRow(ResultSet rs) throws SQLException {
        return new Sentence(
                rs.getInt("id"),
                rs.getInt("prisoner_id"),
                rs.getInt("total_months"),
                rs.getDate("start_date").toLocalDate(),
                rs.getDate("end_date") != null ? rs.getDate("end_date").toLocalDate() : null,
                SentenceStatus.valueOf(rs.getString("status").toUpperCase())
        );
    }

    @Override
    public Sentence save(Sentence entity) {
        String sql = "INSERT INTO sentences (prisoner_id, total_months, start_date, end_date, status) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, entity.getPrisonerId());
            ps.setInt(2, entity.getTotalMonths());
            ps.setDate(3, Date.valueOf(entity.getStartDate()));
            ps.setDate(4, entity.getEndDate() != null ? Date.valueOf(entity.getEndDate()) : null);
            ps.setString(5, entity.getStatus().name().toLowerCase());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            System.out.println("Błąd SQL podczas zapisu wyroku: " + e.getMessage());
            return null;
        }
    }

    @Override
    public void updateStatus(int sentenceId, SentenceStatus status) {
        String sql = "UPDATE sentences SET status = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, status.name().toLowerCase());
            ps.setInt(2, sentenceId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Błąd SQL przy zmianie statusu wyroku: " + e.getMessage());
        }
    }
}
