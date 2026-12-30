package repositories;

import models.Report;

import java.sql.*;

public class ReportRepository extends Repository<Report, Integer> implements IReportRepository {

    public ReportRepository(Connection connection) {
        super(connection, "reports");
    }

    @Override
    protected Report mapRow(ResultSet rs) throws SQLException {
        Integer generatedBy = rs.getObject("generated_by", Integer.class);
        var createdAt = rs.getTimestamp("created_at") != null
                ? rs.getTimestamp("created_at").toLocalDateTime()
                : null;

        return new Report(
                rs.getInt("id"),
                rs.getString("title"),
                rs.getString("description"),
                rs.getString("report_type"),
                generatedBy,
                createdAt
        );
    }

    @Override
    public Report save(Report entity) {
        String sql = "INSERT INTO reports (title, description, report_type, generated_by) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, entity.getTitle());
            ps.setString(2, entity.getDescription());
            ps.setString(3, entity.getReportType());
            ps.setObject(4, entity.getGeneratedBy());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            System.out.println("Błąd SQL podczas zapisu raportu: " + e.getMessage());
            return null;
        }
    }
}
