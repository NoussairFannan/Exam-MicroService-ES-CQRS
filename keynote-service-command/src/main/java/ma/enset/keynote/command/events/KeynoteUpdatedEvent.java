package ma.enset.keynote.command.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class KeynoteUpdatedEvent {
    private String id;
    private String nom;
    private String prenom;
    private String email;
    private String fonction;
}

