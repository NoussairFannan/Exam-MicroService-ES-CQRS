package ma.enset.conference.command.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Duration;
import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ConferenceCreatedEvent {
    private String id;
    private String titre;
    private String type;
    private LocalDateTime date;
    private Duration duree;
    private Integer nombreInscrits;
    private Double score;
}

