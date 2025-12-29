package ma.enset.keynote.command.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class KeynoteRequestDTO {
    private String nom;
    private String prenom;
    private String email;
    private String fonction;
}

