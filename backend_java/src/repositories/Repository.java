package repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class Repository<T, ID> implements IRepository<T, ID> {

    protected final Connection connection;
    private final String tableName;

    protected Repository(Connection connection, String tableName) {
        this.connection = connection;
        this.tableName = tableName;
    }

    // Każda tabela ma inne kolumny przy INSERT/UPDATE, więc save zostaje do napisania w konkretnej klasie
    @Override
    public abstract T save(T entity);

    // Każda konkretna klasa (np. CellRepository) powie tylko, jak złożyć obiekt z wiersza bazy
    protected abstract T mapRow(ResultSet rs) throws SQLException;

    @Override
    public Optional<T> findById(ID id) {
        String sql = "SELECT * FROM " + tableName + " WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Błąd SQL w findById (" + tableName + "): " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public List<T> findAll() {
        List<T> result = new ArrayList<>();
        String sql = "SELECT * FROM " + tableName + " ORDER BY id ASC";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.out.println("Błąd SQL w findAll (" + tableName + "): " + e.getMessage());
        }
        return result;
    }

    @Override
    public void deleteById(ID id) {
        String sql = "DELETE FROM " + tableName + " WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Błąd SQL w deleteById (" + tableName + "): " + e.getMessage());
        }
    }
}
