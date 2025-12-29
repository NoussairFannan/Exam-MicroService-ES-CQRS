package ma.enset.keynote.query.handler;

import lombok.AllArgsConstructor;
import ma.enset.keynote.query.entities.KeynoteProjection;
import ma.enset.keynote.query.events.KeynoteCreatedEvent;
import ma.enset.keynote.query.events.KeynoteDeletedEvent;
import ma.enset.keynote.query.events.KeynoteUpdatedEvent;
import ma.enset.keynote.query.repository.KeynoteProjectionRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class KeynoteEventHandler {
    private final KeynoteProjectionRepository repository;

    @EventHandler
    public void on(KeynoteCreatedEvent event) {
        KeynoteProjection projection = new KeynoteProjection(
                event.getId(),
                event.getNom(),
                event.getPrenom(),
                event.getEmail(),
                event.getFonction()
        );
        repository.save(projection);
    }

    @EventHandler
    public void on(KeynoteUpdatedEvent event) {
        KeynoteProjection projection = repository.findById(event.getId()).orElse(null);
        if (projection != null) {
            projection.setNom(event.getNom());
            projection.setPrenom(event.getPrenom());
            projection.setEmail(event.getEmail());
            projection.setFonction(event.getFonction());
            repository.save(projection);
        }
    }

    @EventHandler
    public void on(KeynoteDeletedEvent event) {
        repository.deleteById(event.getId());
    }
}

