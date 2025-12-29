package ma.enset.conference.query.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewProjection {
    @Id
    private String id;
    private String conferenceId;
    private LocalDate date;
    private String texte;
    private Integer note; // 1 à 5
}

