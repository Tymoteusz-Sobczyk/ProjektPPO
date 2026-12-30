package repositories;

import models.Crime;
import models.PrisonerCrime;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CrimeRepository extends Repository<Crime, Integer> implements ICrimeRepository {

    public CrimeRepository(Connection connection) {
        super(connection, "crimes");
    }

    @Override
    protected Crime mapRow(ResultSet rs) throws SQLException {
        return new Crime(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("description"),
                rs.getInt("default_sentence")
        );
    }

    @Override
    public Crime save(Crime entity) {
        String sql = "INSERT INTO crimes (name, description, default_sentence) VALUES (?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, entity.getName());
            ps.setString(2, entity.getDescription());
            ps.setInt(3, entity.getDefaultSentence());
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            System.out.println("Błąd SQL podczas zapisu przestępstwa: " + e.getMessage());
            return null;
        }
    }

    @Override
    public void addPrisonerCrime(PrisonerCrime pc) {
        String sql = "INSERT INTO prisoner_crimes (prisoner_id, crime_id, crime_date, description, recorded_by) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, pc.getPrisonerId());
            ps.setInt(2, pc.getCrimeId());
            ps.setDate(3, Date.valueOf(pc.getCrimeDate()));
            ps.setString(4, pc.getDescription());
            ps.setObject(5, pc.getRecordedBy());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Błąd SQL przy dodawaniu przewinienia więźnia: " + e.getMessage());
        }
    }

    @Override
    public List<PrisonerCrime> findCrimesByPrisonerId(int prisonerId) {
        List<PrisonerCrime> list = new ArrayList<>();
        String sql = "SELECT * FROM prisoner_crimes WHERE prisoner_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, prisonerId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                var createdAt = rs.getTimestamp("created_at") != null
                        ? rs.getTimestamp("created_at").toLocalDateTime()
                        : null;
                list.add(new PrisonerCrime(
                        rs.getInt("id"),
                        rs.getInt("prisoner_id"),
                        rs.getInt("crime_id"),
                        rs.getDate("crime_date").toLocalDate(),
                        rs.getString("description"),
                        rs.getObject("recorded_by", Integer.class),
                        createdAt
                ));
            }
        } catch (SQLException e) {
            System.out.println("Błąd SQL przy pobieraniu przewinień więźnia: " + e.getMessage());
        }
        return list;
    }
}
