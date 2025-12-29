package ma.enset.conference.command.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ConferenceRequestDTO {
    private String titre;
    private String type;
    private LocalDateTime date;
    private Long dureeMinutes;
    private Integer nombreInscrits;
    private Double score;
}

