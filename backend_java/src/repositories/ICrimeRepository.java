package repositories;

import models.Crime;
import models.PrisonerCrime;
import java.util.List;

public interface ICrimeRepository extends IRepository<Crime, Integer> {
    void addPrisonerCrime(PrisonerCrime prisonerCrime);
    List<PrisonerCrime> findCrimesByPrisonerId(int prisonerId);
}
