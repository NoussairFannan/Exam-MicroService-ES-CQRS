package ma.enset.conference.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.Duration;
import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CreateConferenceCommand {
    @TargetAggregateIdentifier
    private String id;
    private String titre;
    private String type;
    private LocalDateTime date;
    private Duration duree;
    private Integer nombreInscrits;
    private Double score;
}

