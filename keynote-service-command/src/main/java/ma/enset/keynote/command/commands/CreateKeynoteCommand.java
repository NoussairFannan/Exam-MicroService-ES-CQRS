package ma.enset.keynote.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CreateKeynoteCommand {
    @TargetAggregateIdentifier
    private String id;
    private String nom;
    private String prenom;
    private String email;
    private String fonction;
}

