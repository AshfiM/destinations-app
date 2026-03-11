package app;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/dest")
public class DestinationsController {

    private final DestinationService service;

    public DestinationsController(DestinationService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public ResponseEntity<?> getDestinations() {
        List<DestinationEntity> destinationEntityList = service.getAllDestinations();
        return ResponseEntity.ok(destinationEntityList);
    }

    @PostMapping(value = "/insertDest",
    consumes = "application/json",
    produces = "application/json")
    public ResponseEntity<?> insertDestination(@RequestBody DestinationDTO destination) {
        DestinationEntity destinationEntity = new DestinationEntity();
        destinationEntity.setName(destination.getName());
        return ResponseEntity.ok(service.insertDestination(destinationEntity));
    }
    @GetMapping("/{id}")
    public ResponseEntity<DestinationDTO> getDestinationById(@PathVariable Long id) {
        Optional<DestinationEntity> destination = service.getDestinationById(id);
        if (destination.isPresent()) {
            DestinationDTO destinationDTO = new DestinationDTO();
            destinationDTO.setId(id);
            destinationDTO.setName(destination.get().getName());
            return ResponseEntity.ok(destinationDTO);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping(value = "/{id}",
            consumes = "application/json",
            produces = "application/json")
    public ResponseEntity<DestinationDTO> updateDestination(@PathVariable Long id,
                                                            @RequestBody DestinationDTO dest) {
        DestinationEntity destination = service.updateDestination(id, dest);
        DestinationDTO destinationDTO = new DestinationDTO();
        destinationDTO.setName(destination.getName());
        destinationDTO.setId(id);
        return ResponseEntity.ok(destinationDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DestinationDTO> deleteDestinations(@PathVariable Long id) {
        service.deleteDestination(id);
        return ResponseEntity.noContent().build();
    }

}
