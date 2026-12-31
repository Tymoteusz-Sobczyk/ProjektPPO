package services;

import models.AuditLogs;
import repositories.IAuditLogRepository;

import java.lang.reflect.Field;
import java.util.List;

public class AuditLogService implements IAuditLogService {

    private final IAuditLogRepository auditLogRepository;

    public AuditLogService(IAuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    @Override
    public List<AuditLogs> getAllLogs() {
        return auditLogRepository.findAll();
    }

    @Override
    public List<AuditLogs> getLogsByUserId(int userId) {
        // Wyrażenie lambda + Stream API (punkt 9 z wymagań!)
        return auditLogRepository.findAll().stream()
                .filter(log -> log.getUserId() != null && log.getUserId() == userId)
                .toList();
    }

    @Override
    public void logAction(Integer userId, String action, String tableName, Integer recordId, Object entity) {
        // Refleksja (punkt 11 z wymagań!): automatycznie odczytuje nazwę klasy i prywatne pola dowolnego obiektu
        StringBuilder details = new StringBuilder();
        if (entity != null) {
            Class<?> clazz = entity.getClass();
            details.append("Obiekt ").append(clazz.getSimpleName()).append(": ");
            for (Field field : clazz.getDeclaredFields()) {
                field.setAccessible(true);
                try {
                    details.append(field.getName()).append("=").append(field.get(entity)).append("; ");
                } catch (IllegalAccessException e) {
                    details.append(field.getName()).append("=[brak dostępu]; ");
                }
            }
        }
        auditLogRepository.save(new AuditLogs(userId, action, tableName, recordId, details.toString()));
    }
}
