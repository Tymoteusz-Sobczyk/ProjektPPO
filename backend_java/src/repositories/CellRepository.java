package repositories;

import models.Cell;
import models.CellStatus;
import models.CellType;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CellRepository extends Repository<Cell, Integer> implements ICellRepository {

    public CellRepository(Connection connection) {
        super(connection, "cell");
    }

    @Override
    protected Cell mapRow(ResultSet rs) throws SQLException {
        return new Cell(
                rs.getInt("id"),
                rs.getInt("number"),
                rs.getString("pavilion"),
                rs.getInt("floor"),
                rs.getInt("capacity"),
                CellType.valueOf(rs.getString("type").toUpperCase()),
                CellStatus.valueOf(rs.getString("status").toUpperCase())
        );
    }

    @Override
    public Cell save(Cell entity) {
        String sql = "INSERT INTO cell (number, pavilion, floor, capacity, type, status) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, entity.getNumber());
            ps.setString(2, entity.getPavilion());
            ps.setInt(3, entity.getFloor());
            ps.setInt(4, entity.getCapacity());
            ps.setString(5, entity.getType().name().toLowerCase());
            ps.setString(6, entity.getStatus().name().toLowerCase());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            System.out.println("Błąd SQL podczas zapisu celi: " + e.getMessage());
            return null;
        }
    }

    @Override
    public int countActivePrisonersInCell(int cellId) {
        String sql = "SELECT COUNT(*) FROM cell_assignments WHERE cell_id = ? AND end_date IS NULL";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, cellId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("Błąd SQL przy liczeniu więźniów w celi: " + e.getMessage());
        }
        return 0;
    }

    @Override
    public void updateStatus(int cellId, CellStatus status) {
        String sql = "UPDATE cell SET status = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, status.name().toLowerCase());
            ps.setInt(2, cellId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Błąd SQL przy zmianie statusu celi: " + e.getMessage());
        }
    }

    @Override
    public void assignPrisonerToCell(int prisonerId, int cellId) {
        String sql = "INSERT INTO cell_assignments (prisoner_id, cell_id) VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, prisonerId);
            ps.setInt(2, cellId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Błąd SQL przy przypisaniu do celi: " + e.getMessage());
        }
    }

    @Override
    public void closeActiveAssignment(int prisonerId) {
        String sql = "UPDATE cell_assignments SET end_date = CURRENT_DATE WHERE prisoner_id = ? AND end_date IS NULL";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, prisonerId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Błąd SQL przy zamykaniu przypisania: " + e.getMessage());
        }
    }

    @Override
    public Optional<Integer> findActiveCellIdByPrisonerId(int prisonerId) {
        String sql = "SELECT cell_id FROM cell_assignments WHERE prisoner_id = ? AND end_date IS NULL";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, prisonerId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return Optional.of(rs.getInt("cell_id"));
            }
        } catch (SQLException e) {
            System.out.println("Błąd SQL przy szukaniu aktualnej celi więźnia: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public List<Integer> findActivePrisonerIdsInCell(int cellId) {
        List<Integer> prisonerIds = new ArrayList<>();
        String sql = "SELECT prisoner_id FROM cell_assignments WHERE cell_id = ? AND end_date IS NULL";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, cellId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                prisonerIds.add(rs.getInt("prisoner_id"));
            }
        } catch (SQLException e) {
            System.out.println("Błąd SQL przy pobieraniu współlokatorów z celi: " + e.getMessage());
        }
        return prisonerIds;
    }

}
