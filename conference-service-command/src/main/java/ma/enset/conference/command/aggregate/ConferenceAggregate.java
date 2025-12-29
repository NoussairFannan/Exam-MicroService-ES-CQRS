package ma.enset.conference.command.aggregate;

import lombok.Getter;
import lombok.NoArgsConstructor;
import ma.enset.conference.command.commands.AddReviewCommand;
import ma.enset.conference.command.commands.CreateConferenceCommand;
import ma.enset.conference.command.commands.DeleteConferenceCommand;
import ma.enset.conference.command.commands.UpdateConferenceCommand;
import ma.enset.conference.command.events.ConferenceCreatedEvent;
import ma.enset.conference.command.events.ConferenceDeletedEvent;
import ma.enset.conference.command.events.ConferenceUpdatedEvent;
import ma.enset.conference.command.events.ReviewAddedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.Duration;
import java.time.LocalDateTime;

@Aggregate
@NoArgsConstructor
@Getter
public class ConferenceAggregate {
    @AggregateIdentifier
    private String id;
    private String titre;
    private String type;
    private LocalDateTime date;
    private Duration duree;
    private Integer nombreInscrits;
    private Double score;

    @CommandHandler
    public ConferenceAggregate(CreateConferenceCommand command) {
        AggregateLifecycle.apply(new ConferenceCreatedEvent(
                command.getId(),
                command.getTitre(),
                command.getType(),
                command.getDate(),
                command.getDuree(),
                command.getNombreInscrits(),
                command.getScore()
        ));
    }

    @EventSourcingHandler
    public void on(ConferenceCreatedEvent event) {
        this.id = event.getId();
        this.titre = event.getTitre();
        this.type = event.getType();
        this.date = event.getDate();
        this.duree = event.getDuree();
        this.nombreInscrits = event.getNombreInscrits();
        this.score = event.getScore();
    }

    @CommandHandler
    public void handle(UpdateConferenceCommand command) {
        AggregateLifecycle.apply(new ConferenceUpdatedEvent(
                command.getId(),
                command.getTitre(),
                command.getType(),
                command.getDate(),
                command.getDuree(),
                command.getNombreInscrits(),
                command.getScore()
        ));
    }

    @EventSourcingHandler
    public void on(ConferenceUpdatedEvent event) {
        this.titre = event.getTitre();
        this.type = event.getType();
        this.date = event.getDate();
        this.duree = event.getDuree();
        this.nombreInscrits = event.getNombreInscrits();
        this.score = event.getScore();
    }

    @CommandHandler
    public void handle(AddReviewCommand command) {
        AggregateLifecycle.apply(new ReviewAddedEvent(
                command.getReviewId(),
                command.getConferenceId(),
                command.getDate(),
                command.getTexte(),
                command.getNote()
        ));
    }

    @EventSourcingHandler
    public void on(ReviewAddedEvent event) {
    }

    @CommandHandler
    public void handle(DeleteConferenceCommand command) {
        AggregateLifecycle.apply(new ConferenceDeletedEvent(command.getId()));
    }

    @EventSourcingHandler
    public void on(ConferenceDeletedEvent event) {
        AggregateLifecycle.markDeleted();
    }
}

