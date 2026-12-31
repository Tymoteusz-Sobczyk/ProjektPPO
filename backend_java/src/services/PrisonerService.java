package services;

import repositories.IPrisonerRepository;
import repositories.IUserRepository;

public class PrisonerService implements IPrisonerService{
    private final IPrisonerRepository prisonerRepository;
    private final IUserRepository userRepository;

    public PrisonerService(IPrisonerRepository prisonerRepository, IUserRepository userRepository) {
        this.prisonerRepository = prisonerRepository;
        this.userRepository = userRepository;
    }
}
