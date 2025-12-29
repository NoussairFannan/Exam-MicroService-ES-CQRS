package ma.enset.keynote.command.aggregate;

import lombok.Getter;
import lombok.NoArgsConstructor;
import ma.enset.keynote.command.commands.CreateKeynoteCommand;
import ma.enset.keynote.command.commands.DeleteKeynoteCommand;
import ma.enset.keynote.command.commands.UpdateKeynoteCommand;
import ma.enset.keynote.command.events.KeynoteCreatedEvent;
import ma.enset.keynote.command.events.KeynoteDeletedEvent;
import ma.enset.keynote.command.events.KeynoteUpdatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@NoArgsConstructor
@Getter
public class KeynoteAggregate {
    @AggregateIdentifier
    private String id;
    private String nom;
    private String prenom;
    private String email;
    private String fonction;

    @CommandHandler
    public KeynoteAggregate(CreateKeynoteCommand command) {
        AggregateLifecycle.apply(new KeynoteCreatedEvent(
                command.getId(),
                command.getNom(),
                command.getPrenom(),
                command.getEmail(),
                command.getFonction()
        ));
    }

    @EventSourcingHandler
    public void on(KeynoteCreatedEvent event) {
        this.id = event.getId();
        this.nom = event.getNom();
        this.prenom = event.getPrenom();
        this.email = event.getEmail();
        this.fonction = event.getFonction();
    }

    @CommandHandler
    public void handle(UpdateKeynoteCommand command) {
        AggregateLifecycle.apply(new KeynoteUpdatedEvent(
                command.getId(),
                command.getNom(),
                command.getPrenom(),
                command.getEmail(),
                command.getFonction()
        ));
    }

    @EventSourcingHandler
    public void on(KeynoteUpdatedEvent event) {
        this.nom = event.getNom();
        this.prenom = event.getPrenom();
        this.email = event.getEmail();
        this.fonction = event.getFonction();
    }

    @CommandHandler
    public void handle(DeleteKeynoteCommand command) {
        AggregateLifecycle.apply(new KeynoteDeletedEvent(command.getId()));
    }

    @EventSourcingHandler
    public void on(KeynoteDeletedEvent event) {
        AggregateLifecycle.markDeleted();
    }
}

