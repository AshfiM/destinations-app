package app;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

}
