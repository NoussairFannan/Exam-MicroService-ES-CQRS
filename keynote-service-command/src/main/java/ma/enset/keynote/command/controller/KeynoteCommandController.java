package ma.enset.keynote.command.controller;

import lombok.AllArgsConstructor;
import ma.enset.keynote.command.commands.CreateKeynoteCommand;
import ma.enset.keynote.command.commands.DeleteKeynoteCommand;
import ma.enset.keynote.command.commands.UpdateKeynoteCommand;
import ma.enset.keynote.command.dto.KeynoteRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/keynotes")
@AllArgsConstructor
public class KeynoteCommandController {
    private final CommandGateway commandGateway;

    @PostMapping
    public CompletableFuture<String> createKeynote(@RequestBody KeynoteRequestDTO request) {
        String id = UUID.randomUUID().toString();
        CreateKeynoteCommand command = new CreateKeynoteCommand(
                id,
                request.getNom(),
                request.getPrenom(),
                request.getEmail(),
                request.getFonction()
        );
        return commandGateway.send(command);
    }

    @PutMapping("/{id}")
    public CompletableFuture<String> updateKeynote(
            @PathVariable String id,
            @RequestBody KeynoteRequestDTO request) {
        UpdateKeynoteCommand command = new UpdateKeynoteCommand(
                id,
                request.getNom(),
                request.getPrenom(),
                request.getEmail(),
                request.getFonction()
        );
        return commandGateway.send(command);
    }

    @DeleteMapping("/{id}")
    public CompletableFuture<String> deleteKeynote(@PathVariable String id) {
        DeleteKeynoteCommand command = new DeleteKeynoteCommand(id);
        return commandGateway.send(command);
    }
}

