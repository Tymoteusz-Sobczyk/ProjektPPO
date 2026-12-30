package repositories;

import models.AuditLogs;

import java.sql.*;

public class AuditLogRepository extends Repository<AuditLogs, Integer> implements IAuditLogRepository {

    public AuditLogRepository(Connection connection) {
        super(connection, "audit_logs");
    }

    @Override
    protected AuditLogs mapRow(ResultSet rs) throws SQLException {
        Integer userId = rs.getObject("user_id", Integer.class);
        Integer recordId = rs.getObject("record_id", Integer.class);
        var createdAt = rs.getTimestamp("created_at") != null
                ? rs.getTimestamp("created_at").toLocalDateTime()
                : null;

        return new AuditLogs(
                rs.getInt("id"),
                userId,
                rs.getString("action"),
                rs.getString("table_name"),
                recordId,
                rs.getString("details"),
                createdAt
        );
    }

    @Override
    public AuditLogs save(AuditLogs entity) {
        String sql = "INSERT INTO audit_logs (user_id, action, table_name, record_id, details) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, entity.getUserId());
            ps.setString(2, entity.getAction());
            ps.setString(3, entity.getTableName());
            ps.setObject(4, entity.getRecordId());
            ps.setString(5, entity.getDetails());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            System.out.println("Błąd SQL podczas zapisu logu audytowego: " + e.getMessage());
            return null;
        }
    }
}
