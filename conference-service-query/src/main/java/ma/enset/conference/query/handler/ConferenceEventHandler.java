package ma.enset.conference.query.handler;

import lombok.AllArgsConstructor;
import ma.enset.conference.query.entities.ConferenceProjection;
import ma.enset.conference.query.entities.ReviewProjection;
import ma.enset.conference.query.events.ConferenceCreatedEvent;
import ma.enset.conference.query.events.ConferenceDeletedEvent;
import ma.enset.conference.query.events.ConferenceUpdatedEvent;
import ma.enset.conference.query.events.ReviewAddedEvent;
import ma.enset.conference.query.repository.ConferenceProjectionRepository;
import ma.enset.conference.query.repository.ReviewProjectionRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class ConferenceEventHandler {
    private final ConferenceProjectionRepository conferenceRepository;
    private final ReviewProjectionRepository reviewRepository;

    @EventHandler
    public void on(ConferenceCreatedEvent event) {
        ConferenceProjection projection = new ConferenceProjection(
                event.getId(),
                event.getTitre(),
                event.getType(),
                event.getDate(),
                event.getDuree(),
                event.getNombreInscrits(),
                event.getScore()
        );
        conferenceRepository.save(projection);
    }

    @EventHandler
    public void on(ConferenceUpdatedEvent event) {
        ConferenceProjection projection = conferenceRepository.findById(event.getId()).orElse(null);
        if (projection != null) {
            projection.setTitre(event.getTitre());
            projection.setType(event.getType());
            projection.setDate(event.getDate());
            projection.setDuree(event.getDuree());
            projection.setNombreInscrits(event.getNombreInscrits());
            projection.setScore(event.getScore());
            conferenceRepository.save(projection);
        }
    }

    @EventHandler
    public void on(ReviewAddedEvent event) {
        ReviewProjection review = new ReviewProjection(
                event.getReviewId(),
                event.getConferenceId(),
                event.getDate(),
                event.getTexte(),
                event.getNote()
        );
        reviewRepository.save(review);

        // Mise à jour du score de la conférence
        ConferenceProjection conference = conferenceRepository.findById(event.getConferenceId()).orElse(null);
        if (conference != null) {
            List<ReviewProjection> reviews = reviewRepository.findByConferenceId(event.getConferenceId());
            double averageScore = reviews.stream()
                    .mapToInt(ReviewProjection::getNote)
                    .average()
                    .orElse(0.0);
            conference.setScore(averageScore);
            conferenceRepository.save(conference);
        }
    }

    @EventHandler
    public void on(ConferenceDeletedEvent event) {
        conferenceRepository.deleteById(event.getId());
        reviewRepository.deleteAll(reviewRepository.findByConferenceId(event.getId()));
    }
}

