package ma.enset.keynote.query.controller;

import lombok.AllArgsConstructor;
import ma.enset.keynote.query.entities.KeynoteProjection;
import ma.enset.keynote.query.repository.KeynoteProjectionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/keynotes")
@AllArgsConstructor
public class KeynoteQueryController {
    private final KeynoteProjectionRepository repository;

    @GetMapping
    public List<KeynoteProjection> getAllKeynotes() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<KeynoteProjection> getKeynoteById(@PathVariable String id) {
        Optional<KeynoteProjection> keynote = repository.findById(id);
        return keynote.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

