package repositories;

import models.Prisoner;
import java.util.Optional;

public interface IPrisonerRepository extends IRepository<Prisoner, Integer> {
    Optional<Prisoner> findByUserId(int userId);
    void updateActive(int prisonerId, boolean active);
}
