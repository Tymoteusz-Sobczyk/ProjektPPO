package services;

import repositories.IDenunciationRepository;

public class DenunciationService implements IDenunciationService {
    private final IDenunciationRepository denunciationRepository;

    public DenunciationService(IDenunciationRepository denunciationRepository) {
        this.denunciationRepository = denunciationRepository;
    }
}
