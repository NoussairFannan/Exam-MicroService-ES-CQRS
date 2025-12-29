package ma.enset.conference.command.controller;

import lombok.AllArgsConstructor;
import ma.enset.conference.command.commands.AddReviewCommand;
import ma.enset.conference.command.commands.CreateConferenceCommand;
import ma.enset.conference.command.commands.DeleteConferenceCommand;
import ma.enset.conference.command.commands.UpdateConferenceCommand;
import ma.enset.conference.command.dto.ConferenceRequestDTO;
import ma.enset.conference.command.dto.ReviewRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/conferences")
@CrossOrigin("*")
@AllArgsConstructor
public class ConferenceCommandController {
    private final CommandGateway commandGateway;

    @PostMapping
    public CompletableFuture<String> createConference(@RequestBody ConferenceRequestDTO request) {
        String id = UUID.randomUUID().toString();
        CreateConferenceCommand command = new CreateConferenceCommand(
                id,
                request.getTitre(),
                request.getType(),
                request.getDate(),
                Duration.ofMinutes(request.getDureeMinutes()),
                request.getNombreInscrits(),
                request.getScore()
        );
        return commandGateway.send(command);
    }

    @PutMapping("/{id}")
    public CompletableFuture<String> updateConference(
            @PathVariable String id,
            @RequestBody ConferenceRequestDTO request) {
        UpdateConferenceCommand command = new UpdateConferenceCommand(
                id,
                request.getTitre(),
                request.getType(),
                request.getDate(),
                Duration.ofMinutes(request.getDureeMinutes()),
                request.getNombreInscrits(),
                request.getScore()
        );
        return commandGateway.send(command);
    }

    @PostMapping("/{id}/reviews")
    public CompletableFuture<String> addReview(
            @PathVariable String id,
            @RequestBody ReviewRequestDTO request) {
        String reviewId = UUID.randomUUID().toString();
        AddReviewCommand command = new AddReviewCommand(
                reviewId,
                id,
                request.getDate(),
                request.getTexte(),
                request.getNote()
        );
        return commandGateway.send(command);
    }

    @DeleteMapping("/{id}")
    public CompletableFuture<String> deleteConference(@PathVariable String id) {
        DeleteConferenceCommand command = new DeleteConferenceCommand(id);
        return commandGateway.send(command);
    }
}

