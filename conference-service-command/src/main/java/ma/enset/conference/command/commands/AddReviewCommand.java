package ma.enset.conference.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDate;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class AddReviewCommand {
    private String reviewId;
    @TargetAggregateIdentifier
    private String conferenceId;
    private LocalDate date;
    private String texte;
    private Integer note; // 1 a 5
}

