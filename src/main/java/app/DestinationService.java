package app;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DestinationService {
    private final DestinationsRepository repository;

    public DestinationService(DestinationsRepository repository) {
        this.repository = repository;
    }

    public List<DestinationEntity> getAllDestinations() {
        return repository.findAll();
    }

    public DestinationEntity insertDestination(DestinationEntity destination) {
        return repository.save(destination);
    }


}
