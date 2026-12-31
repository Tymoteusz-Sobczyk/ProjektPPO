package services;

import repositories.ISentenceRepository;

public class SentenceService implements ISentenceService {
    private final ISentenceRepository sentenceRepository;

    public SentenceService(ISentenceRepository sentenceRepository) {
        this.sentenceRepository = sentenceRepository;
    }
}
