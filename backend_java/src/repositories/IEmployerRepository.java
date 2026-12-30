package repositories;

import models.Employer;
import java.util.Optional;

public interface IEmployerRepository extends IRepository<Employer, Integer> {
    Optional<Employer> findByUserId(int userId);
    void updateActive(int employerId, boolean active);
}
