package repositories;

import models.Cell;
import models.CellStatus;

import java.util.List;
import java.util.Optional;

public interface ICellRepository extends IRepository<Cell, Integer> {
    int countActivePrisonersInCell(int cellId);
    void updateStatus(int cellId, CellStatus status);
    void assignPrisonerToCell(int prisonerId, int cellId);
    void closeActiveAssignment(int prisonerId);
    Optional<Integer> findActiveCellIdByPrisonerId(int prisonerId);
    List<Integer> findActivePrisonerIdsInCell(int cellId);

}
