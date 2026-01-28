package app;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DestinationService {
    private final Repository repository;

    public DestinationService(Repository repository) {
        this.repository = repository;
    }

    public List<DestinationEntity> getAllDestinations() {
        return repository.findAll();
    }

}
