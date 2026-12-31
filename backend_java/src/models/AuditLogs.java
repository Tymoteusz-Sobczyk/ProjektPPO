package models;

import java.time.LocalDateTime;

public class AuditLogs {
    private int id;
    private Integer userId;
    private String action;
    private String tableName;
    private Integer recordId;
    private String details;
    private LocalDateTime createdAt;

    public AuditLogs(int id, Integer userId, String action, String tableName, Integer recordId, String details, LocalDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.action = action;
        this.tableName = tableName;
        this.recordId = recordId;
        this.details = details;
        this.createdAt = createdAt;
    }

    public AuditLogs(Integer userId, String action, String tableName, Integer recordId, String details) {
        this.userId = userId;
        this.action = action;
        this.tableName = tableName;
        this.recordId = recordId;
        this.details = details;
    }

    public int getId() {return id;}
    public Integer getUserId() {return userId;}
    public String getAction() {return action;}
    public String getTableName() {return tableName;}
    public Integer getRecordId() {return recordId;}
    public String getDetails() {return details;}
    public LocalDateTime getCreatedAt() {return createdAt;}

    @Override
    public String toString() {
        return "Log audytu nr. " + id +
                ", ID użytkownika: " + (userId != null ? userId : "brak") +
                ", akcja: '" + action + '\'' +
                ", tabela: '" + tableName + '\'' +
                ", ID rekordu: " + (recordId != null ? recordId : "brak") +
                ", szczegóły: '" + details + '\'' +
                ", data utworzenia: " + createdAt ;
    }

}
