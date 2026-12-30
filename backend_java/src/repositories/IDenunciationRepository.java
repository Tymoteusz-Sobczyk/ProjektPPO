package repositories;

import models.Denunciation;
import models.DenunciationStatus;

public interface IDenunciationRepository extends IRepository<Denunciation, Integer> {
    void updateStatus(int denunciationId, DenunciationStatus status, int reviewedBy);
}
