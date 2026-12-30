package repositories;

import java.sql.Connection;

public class PrisonerRepository implements IPrisonerRepository {

    private final Connection connection;

    public PrisonerRepository(Connection connection) {
        this.connection = connection;
    }
}