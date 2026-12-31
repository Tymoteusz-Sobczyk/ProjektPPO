package services;

import models.AuditLogs;
import java.util.List;

public interface IAuditLogService {
    List<AuditLogs> getAllLogs();
    List<AuditLogs> getLogsByUserId(int userId);
    void logAction(Integer userId, String action, String tableName, Integer recordId, Object entity);
}
