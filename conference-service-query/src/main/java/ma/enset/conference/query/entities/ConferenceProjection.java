package ma.enset.conference.query.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Duration;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConferenceProjection {
    @Id
    private String id;
    private String titre;
    private String type;
    private LocalDateTime date;
    private Duration duree;
    private Integer nombreInscrits;
    private Double score;
}

