package ma.enset.keynote.query.repository;

import ma.enset.keynote.query.entities.KeynoteProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KeynoteProjectionRepository extends JpaRepository<KeynoteProjection, String> {
}

