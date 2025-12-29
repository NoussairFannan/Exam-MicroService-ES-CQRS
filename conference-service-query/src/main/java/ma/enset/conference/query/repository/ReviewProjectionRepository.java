package ma.enset.conference.query.repository;

import ma.enset.conference.query.entities.ReviewProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewProjectionRepository extends JpaRepository<ReviewProjection, String> {
    List<ReviewProjection> findByConferenceId(String conferenceId);
}

