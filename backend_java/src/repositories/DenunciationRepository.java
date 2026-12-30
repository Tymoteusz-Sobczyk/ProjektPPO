package repositories;

import models.Denunciation;
import models.DenunciationStatus;

import java.sql.*;

public class DenunciationRepository extends Repository<Denunciation, Integer> implements IDenunciationRepository {

    public DenunciationRepository(Connection connection) {
        super(connection, "denunciations");
    }

    @Override
    protected Denunciation mapRow(ResultSet rs) throws SQLException {
        Integer reporterId = rs.getObject("reporter_id", Integer.class);
        Integer reviewedBy = rs.getObject("reviewed_by", Integer.class);
        var createdAt = rs.getTimestamp("created_at") != null
                ? rs.getTimestamp("created_at").toLocalDateTime()
                : null;

        return new Denunciation(
                rs.getInt("id"),
                reporterId,
                rs.getInt("reported_prisoner_id"),
                rs.getString("description"),
                createdAt,
                DenunciationStatus.valueOf(rs.getString("status").toUpperCase()),
                reviewedBy
        );
    }

    @Override
    public Denunciation save(Denunciation entity) {
        String sql = "INSERT INTO denunciations (reporter_id, reported_prisoner_id, description, status) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, entity.getReporterId()); // obsługuje zarówno konkretne ID, jak i null (anonimowy)
            ps.setInt(2, entity.getReportedPrisonerId());
            ps.setString(3, entity.getDescription());
            ps.setString(4, entity.getStatus().name().toLowerCase());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            System.out.println("Błąd SQL podczas zapisu donosu: " + e.getMessage());
            return null;
        }
    }

    @Override
    public void updateStatus(int denunciationId, DenunciationStatus status, int reviewedBy) {
        String sql = "UPDATE denunciations SET status = ?, reviewed_by = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, status.name().toLowerCase());
            ps.setInt(2, reviewedBy);
            ps.setInt(3, denunciationId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Błąd SQL przy aktualizacji statusu donosu: " + e.getMessage());
        }
    }
}
