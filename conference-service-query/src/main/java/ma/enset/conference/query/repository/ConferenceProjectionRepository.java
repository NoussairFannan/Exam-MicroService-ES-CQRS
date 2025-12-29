package ma.enset.conference.query.repository;

import ma.enset.conference.query.entities.ConferenceProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConferenceProjectionRepository extends JpaRepository<ConferenceProjection, String> {
}

