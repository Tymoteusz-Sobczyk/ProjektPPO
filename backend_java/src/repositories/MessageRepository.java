package repositories;

import java.sql.Connection;

public class MessageRepository implements IMessageRepository {

    private final Connection connection;

    public MessageRepository(Connection connection) {
        this.connection = connection;
    }
}