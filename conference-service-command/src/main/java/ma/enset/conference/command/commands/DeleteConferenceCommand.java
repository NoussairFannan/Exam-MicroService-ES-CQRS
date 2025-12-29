package ma.enset.conference.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class DeleteConferenceCommand {
    @TargetAggregateIdentifier
    private String id;
}

