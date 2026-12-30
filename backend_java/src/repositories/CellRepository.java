package repositories;

import java.sql.Connection;

public class CellRepository implements ICellRepository {

    private final Connection connection;

    public CellRepository(Connection connection) {
        this.connection = connection;
    }
}