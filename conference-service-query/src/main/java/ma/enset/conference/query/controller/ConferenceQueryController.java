package ma.enset.conference.query.controller;

import lombok.AllArgsConstructor;
import ma.enset.conference.query.entities.ConferenceProjection;
import ma.enset.conference.query.entities.ReviewProjection;
import ma.enset.conference.query.repository.ConferenceProjectionRepository;
import ma.enset.conference.query.repository.ReviewProjectionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/conferences")
@AllArgsConstructor
public class ConferenceQueryController {
    private final ConferenceProjectionRepository conferenceRepository;
    private final ReviewProjectionRepository reviewRepository;

    @GetMapping
    public List<ConferenceProjection> getAllConferences() {
        return conferenceRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConferenceProjection> getConferenceById(@PathVariable String id) {
        Optional<ConferenceProjection> conference = conferenceRepository.findById(id);
        return conference.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/reviews")
    public List<ReviewProjection> getReviewsByConferenceId(@PathVariable String id) {
        return reviewRepository.findByConferenceId(id);
    }
}

