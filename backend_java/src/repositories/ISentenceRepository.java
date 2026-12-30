package repositories;

import models.Sentence;
import models.SentenceStatus;

public interface ISentenceRepository extends IRepository<Sentence, Integer> {
    void updateStatus(int sentenceId, SentenceStatus status);
}
