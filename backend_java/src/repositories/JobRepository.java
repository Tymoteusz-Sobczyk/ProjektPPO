package repositories;

import java.sql.Connection;

public class JobRepository implements IJobRepository {

    private final Connection connection;

    public JobRepository(Connection connection) {
        this.connection = connection;
    }
}
