package services;

import repositories.ICrimeRepository;

public class CrimeService implements ICrimeService {
    private final ICrimeRepository crimeRepository;

    public CrimeService(ICrimeRepository crimeRepository) {
        this.crimeRepository = crimeRepository;
    }
}
