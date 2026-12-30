package repositories;

import models.Inspection;
import models.InspectionStatus;

import java.sql.*;

public class InspectionRepository extends Repository<Inspection, Integer> implements IInspectionRepository {

    public InspectionRepository(Connection connection) {
        super(connection, "inspections");
    }

    @Override
    protected Inspection mapRow(ResultSet rs) throws SQLException {
        var inspectionDate = rs.getTimestamp("inspection_date") != null
                ? rs.getTimestamp("inspection_date").toLocalDateTime()
                : null;

        return new Inspection(
                rs.getInt("id"),
                rs.getInt("cell_id"),
                rs.getInt("employer_id"),
                inspectionDate,
                rs.getString("notes"),
                InspectionStatus.valueOf(rs.getString("status").toUpperCase())
        );
    }

    @Override
    public Inspection save(Inspection entity) {
        String sql = "INSERT INTO inspections (cell_id, employer_id, notes, status) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, entity.getCellId());
            ps.setInt(2, entity.getEmployerId());
            ps.setString(3, entity.getNotes());
            ps.setString(4, entity.getStatus().name().toLowerCase());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            System.out.println("Błąd SQL podczas zapisu inspekcji: " + e.getMessage());
            return null;
        }
    }
}
