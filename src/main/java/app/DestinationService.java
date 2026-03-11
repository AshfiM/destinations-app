package app;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
    public Optional<DestinationEntity> getDestinationById(Long id) {
        return repository.findById(id);
    }

    public DestinationEntity updateDestination(Long id, DestinationDTO dest) {
        DestinationEntity upDest = repository.findById(id).
                orElseThrow(() -> new RuntimeException("invalid Id"));
        upDest.setName(dest.getName());
        return repository.save(upDest);
    }

    public void deleteDestination(Long id) {
        DestinationEntity delEntity = repository.findById(id).
                orElseThrow(() -> new ResourceNotFoundException("Invalid ID"));
        repository.delete(delEntity);
    }


}
