package ma.enset.conference.command.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ReviewAddedEvent {
    private String reviewId;
    private String conferenceId;
    private LocalDate date;
    private String texte;
    private Integer note;
}

